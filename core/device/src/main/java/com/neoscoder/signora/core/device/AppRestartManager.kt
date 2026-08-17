package com.neoscoder.signora.core.device

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.os.Process
import android.os.SystemClock
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/** The RESTART_APP remote command: no Device Owner privilege needed, works on any device. */
interface AppRestartManager {
    fun scheduleRestart()
}

@Singleton
class AndroidAppRestartManager @Inject constructor(
    @ApplicationContext private val context: Context,
) : AppRestartManager {

    override fun scheduleRestart() {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(context.packageName)
        if (launchIntent != null) {
            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                launchIntent,
                PendingIntent.FLAG_IMMUTABLE,
            )
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            alarmManager.set(
                AlarmManager.ELAPSED_REALTIME,
                SystemClock.elapsedRealtime() + RESTART_DELAY_MILLIS,
                pendingIntent,
            )
        }
        Process.killProcess(Process.myPid())
    }

    private companion object {
        const val RESTART_DELAY_MILLIS = 500L
    }
}
