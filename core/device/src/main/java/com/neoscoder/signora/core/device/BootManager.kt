package com.neoscoder.signora.core.device

import android.content.Context
import android.content.Intent
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

private const val TAG = "BootManager"

/**
 * Only device-owner-provisioned installs attempt a direct launch on boot —
 * Android 10+ blocks background-activity-starts otherwise (a guaranteed
 * crash to attempt unconditionally). A non-device-owner install relies on
 * the existing `LEANBACK_LAUNCHER` intent filter instead. Resolves the
 * launcher activity via `PackageManager` rather than a hardcoded class
 * reference, since `core:device` can't depend on `app`.
 */
interface BootManager {
    fun handleBootCompleted()
}

class AndroidBootManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val kioskManager: KioskManager,
) : BootManager {

    override fun handleBootCompleted() {
        if (!kioskManager.isDeviceOwner) {
            Log.i(TAG, "Boot completed; not device-owner-provisioned, relying on LEANBACK_LAUNCHER (see docs/DEVICE_PROVISIONING.md)")
            return
        }

        val launchIntent = context.packageManager.getLaunchIntentForPackage(context.packageName)
        if (launchIntent == null) {
            Log.w(TAG, "No launch intent found for ${context.packageName}")
            return
        }
        launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(launchIntent)
    }
}
