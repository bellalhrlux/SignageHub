package com.neoscoder.signora.sync

import com.neoscoder.signora.core.device.AppRestartManager
import com.neoscoder.signora.core.device.KioskManager
import com.neoscoder.signora.core.logging.AppLogger
import com.neoscoder.signora.core.model.AppError
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.model.DeviceCommand
import com.neoscoder.signora.core.model.DeviceCommandHandler
import com.neoscoder.signora.core.model.PendingCommand
import com.neoscoder.signora.core.model.repository.ContentRepository
import java.io.File
import javax.inject.Inject

private const val TAG = "DeviceCommandHandler"

/**
 * The concrete executor behind [DeviceCommandHandler] — lives in `sync`
 * because it's the module that already aggregates `core:device` (platform
 * actions), `core:model` repositories, and the WorkManager-backed sync loop.
 * Whoever calls [handle] doesn't need to know any of that; only how a
 * [PendingCommand] got here (today: [HeartbeatWorker] polling) is
 * transport-specific, not this class.
 */
class DefaultDeviceCommandHandler @Inject constructor(
    private val syncScheduler: SyncScheduler,
    private val appRestartManager: AppRestartManager,
    private val kioskManager: KioskManager,
    private val contentRepository: ContentRepository,
    @MediaStorageDir private val storageDir: File,
    private val appLogger: AppLogger,
) : DeviceCommandHandler {

    override suspend fun handle(command: PendingCommand): AppResult<Unit> {
        appLogger.info(TAG, "Handling ${command.type} (${command.id})")
        return when (command.type) {
            DeviceCommand.SYNC_NOW -> {
                syncScheduler.enqueueNow()
                AppResult.Success(Unit)
            }
            DeviceCommand.RESTART_APP -> {
                appRestartManager.scheduleRestart()
                AppResult.Success(Unit)
            }
            DeviceCommand.REBOOT_DEVICE -> {
                if (kioskManager.rebootDevice()) {
                    AppResult.Success(Unit)
                } else {
                    AppResult.Error(AppError.UnknownError("REBOOT_DEVICE requires Device Owner provisioning"))
                }
            }
            DeviceCommand.CLEAR_CACHE -> {
                clearCache()
                AppResult.Success(Unit)
            }
        }
    }

    private suspend fun clearCache() {
        contentRepository.clearDownloadedMedia()
        storageDir.listFiles()?.forEach { it.delete() }
        syncScheduler.enqueueNow()
    }
}
