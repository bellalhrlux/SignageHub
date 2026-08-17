package com.neoscoder.signora.core.device

import android.app.Activity
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "KioskManager"

/**
 * `Activity.startLockTask()`/`stopLockTask()` are the same call regardless of
 * provisioning state: on a plain device they trigger OS-level "screen
 * pinning" (user must confirm, dismissible from the notification shade); once
 * this app is actually Device Owner-provisioned (see
 * docs/DEVICE_PROVISIONING.md — never done automatically, that's a
 * deliberate one-way device change) and allowlisted, the identical call
 * becomes silent, enforced kiosk lock task. Nothing in this class needs to
 * know which mode it's in.
 */
interface KioskManager {
    val isDeviceOwner: Boolean
    fun startLockTask(activity: Activity)
    fun stopLockTask(activity: Activity)

    /**
     * The REBOOT_DEVICE remote command. `DevicePolicyManager.reboot()` is
     * itself Device-Owner-gated, so this is honest rather than best-effort:
     * returns `false` (not attempted) when not device-owner-provisioned,
     * instead of silently doing nothing and reporting success.
     */
    fun rebootDevice(): Boolean
}

@Singleton
class AndroidKioskManager @Inject constructor(
    @ApplicationContext private val context: Context,
) : KioskManager {

    private val devicePolicyManager: DevicePolicyManager
        get() = context.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager

    override val isDeviceOwner: Boolean
        get() = devicePolicyManager.isDeviceOwnerApp(context.packageName)

    override fun startLockTask(activity: Activity) {
        try {
            if (isDeviceOwner) {
                val admin = ComponentName(context, SignoraDeviceAdminReceiver::class.java)
                devicePolicyManager.setLockTaskPackages(admin, arrayOf(context.packageName))
            }
            activity.startLockTask()
        } catch (e: IllegalStateException) {
            Log.w(TAG, "startLockTask failed (already locked, or activity not resumed)", e)
        }
    }

    override fun stopLockTask(activity: Activity) {
        try {
            activity.stopLockTask()
        } catch (e: IllegalStateException) {
            Log.w(TAG, "stopLockTask failed (not currently locked)", e)
        }
    }

    override fun rebootDevice(): Boolean {
        if (!isDeviceOwner) {
            Log.w(TAG, "rebootDevice requested but not device-owner-provisioned; not attempted")
            return false
        }
        return try {
            val admin = ComponentName(context, SignoraDeviceAdminReceiver::class.java)
            devicePolicyManager.reboot(admin)
            true
        } catch (e: SecurityException) {
            Log.w(TAG, "rebootDevice failed", e)
            false
        }
    }
}
