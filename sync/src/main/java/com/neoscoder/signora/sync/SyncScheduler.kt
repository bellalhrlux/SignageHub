package com.neoscoder.signora.sync

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.neoscoder.signora.sync.worker.SyncWorker
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/**
 * Enqueues the sync loop: a one-time request so a fresh install/launch syncs
 * immediately (observable without waiting), plus a periodic request to keep
 * it self-sustaining. The periodic request gets an initial delay equal to
 * its own interval — without it, WorkManager runs a brand-new periodic
 * request's first execution immediately too, which would race two concurrent
 * `SyncEngine.runSync()` passes against the same database on first launch.
 */
class SyncScheduler @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    fun enqueue() {
        val workManager = WorkManager.getInstance(context)

        workManager.enqueueUniqueWork(
            INITIAL_SYNC_WORK_NAME,
            ExistingWorkPolicy.KEEP,
            OneTimeWorkRequestBuilder<SyncWorker>().build(),
        )

        workManager.enqueueUniquePeriodicWork(
            PERIODIC_SYNC_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            PeriodicWorkRequestBuilder<SyncWorker>(PERIODIC_INTERVAL_MINUTES, TimeUnit.MINUTES)
                .setInitialDelay(PERIODIC_INTERVAL_MINUTES, TimeUnit.MINUTES)
                .build(),
        )
    }

    /** The SYNC_NOW remote command: forces a fresh run regardless of anything already queued. */
    fun enqueueNow() {
        WorkManager.getInstance(context).enqueueUniqueWork(
            INITIAL_SYNC_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            OneTimeWorkRequestBuilder<SyncWorker>().build(),
        )
    }

    private companion object {
        const val INITIAL_SYNC_WORK_NAME = "signora_initial_sync"
        const val PERIODIC_SYNC_WORK_NAME = "signora_periodic_sync"
        const val PERIODIC_INTERVAL_MINUTES = 15L
    }
}
