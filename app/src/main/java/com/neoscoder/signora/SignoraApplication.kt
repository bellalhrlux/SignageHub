package com.neoscoder.signora

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.neoscoder.signora.core.data.seed.LocalDataSeeder
import com.neoscoder.signora.sync.HeartbeatScheduler
import com.neoscoder.signora.sync.SyncScheduler
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class SignoraApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var localDataSeeder: LocalDataSeeder

    @Inject
    lateinit var syncScheduler: SyncScheduler

    @Inject
    lateinit var heartbeatScheduler: HeartbeatScheduler

    @Inject
    lateinit var hiltWorkerFactory: HiltWorkerFactory

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        applicationScope.launch {
            localDataSeeder.ensureDefaults()
            syncScheduler.enqueue()
            heartbeatScheduler.enqueue()
        }
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(hiltWorkerFactory)
            .build()
}
