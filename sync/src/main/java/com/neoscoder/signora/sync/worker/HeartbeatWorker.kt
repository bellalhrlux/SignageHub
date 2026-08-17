package com.neoscoder.signora.sync.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.neoscoder.signora.core.device.DeviceHealthManager
import com.neoscoder.signora.core.logging.AppLogger
import com.neoscoder.signora.core.media.SignagePlayerManager
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.model.DeviceCommandHandler
import com.neoscoder.signora.core.model.repository.DeviceRepository
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.CommandDto
import com.neoscoder.signora.core.network.dto.HeartbeatRequestDto
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource
import com.neoscoder.signora.sync.toDomain
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

private const val TAG = "HeartbeatWorker"

/**
 * The "repository abstraction for sending heartbeat information" the spec
 * asks for — `DeviceRemoteDataSource.heartbeat(...)` has existed since
 * Phase 4/5; this is what finally calls it, on the existing WorkManager loop
 * (mirrors [SyncWorker]'s shape exactly).
 */
@HiltWorker
class HeartbeatWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val deviceRepository: DeviceRepository,
    private val deviceRemoteDataSource: DeviceRemoteDataSource,
    private val deviceHealthManager: DeviceHealthManager,
    private val signagePlayerManager: SignagePlayerManager,
    private val deviceCommandHandler: DeviceCommandHandler,
    private val appLogger: AppLogger,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val device = deviceRepository.observeDevice().first()
        if (device == null) {
            appLogger.debug(TAG, "No registered device yet; skipping heartbeat")
            return Result.success()
        }

        val health = deviceHealthManager.snapshot()
        val currentContentId = signagePlayerManager.state.value.currentItem?.id
        val request = HeartbeatRequestDto(currentContentId = currentContentId, appVersion = health.appVersion)

        return when (val result = deviceRemoteDataSource.heartbeat(request)) {
            is AppResult.Success -> {
                handlePendingCommands(result.data.pendingCommands)
                Result.success()
            }
            is AppResult.Error -> {
                appLogger.warning(TAG, "Heartbeat failed: ${result.error.message}")
                Result.retry()
            }
        }
    }

    /**
     * Today's transport is heartbeat-response polling; a single malformed or
     * unrecognized command (e.g. a future command type this build predates)
     * must never abort the rest of the batch or fail the whole heartbeat —
     * same "a single item's failure can't sink the rest" rule as
     * [com.neoscoder.signora.sync.ContentDownloader].
     */
    private suspend fun handlePendingCommands(commandDtos: List<CommandDto>) {
        for (commandDto in commandDtos) {
            try {
                val command = commandDto.toDomain()
                val outcome = deviceCommandHandler.handle(command)
                deviceRemoteDataSource.acknowledgeCommand(
                    CommandAckRequestDto(
                        commandId = command.id,
                        success = outcome is AppResult.Success,
                        message = (outcome as? AppResult.Error)?.error?.message,
                    ),
                )
            } catch (e: IllegalArgumentException) {
                appLogger.warning(TAG, "Skipping unrecognized command ${commandDto.id} (${commandDto.type})", e)
            }
        }
    }
}
