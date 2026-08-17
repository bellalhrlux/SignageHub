package com.neoscoder.signora.sync

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.neoscoder.signora.sync.worker.HeartbeatWorker
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/**
 * Periodic only — unlike [SyncScheduler], there's no "observable right away"
 * need for a heartbeat, so no one-time request and no launch-time collision
 * to avoid.
 */
class HeartbeatScheduler @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    fun enqueue() {
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            PERIODIC_HEARTBEAT_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            PeriodicWorkRequestBuilder<HeartbeatWorker>(PERIODIC_INTERVAL_MINUTES, TimeUnit.MINUTES).build(),
        )
    }

    private companion object {
        const val PERIODIC_HEARTBEAT_WORK_NAME = "signora_periodic_heartbeat"
        const val PERIODIC_INTERVAL_MINUTES = 15L
    }
}
