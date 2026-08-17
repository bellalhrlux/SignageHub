package com.neoscoder.signora.sync.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.neoscoder.signora.core.logging.AppLogger
import com.neoscoder.signora.sync.SyncEngine
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

private const val TAG = "SyncWorker"

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val syncEngine: SyncEngine,
    private val appLogger: AppLogger,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            syncEngine.runSync()
            Result.success()
        } catch (e: Exception) {
            appLogger.error(TAG, "Sync run threw unexpectedly", e)
            Result.retry()
        }
    }
}
