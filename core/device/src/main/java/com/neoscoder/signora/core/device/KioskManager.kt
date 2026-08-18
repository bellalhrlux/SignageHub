package com.neoscoder.signora.core.device

import android.app.Activity
import android.app.ActivityManager
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.UserManager
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "KioskManager"

/**
 * Phase 2: Lock Task is only ever actually engaged when this app is
 * Device-Owner-provisioned — a non-provisioned device is "Normal/Launcher"
 * (Phase 1's HOME role only, no kiosk attempt at all). This replaces Phase
 * 6's "screen pinning as a non-owner fallback" behavior: that pinning never
 * functionally engaged on TV hardware anyway (see docs/DEVICE_PROVISIONING.md's
 * known-limitations section), so gating on [isDeviceOwner] loses nothing real
 * while matching the production kiosk model exactly — every non-trivial
 * kiosk behavior (Lock Task, its features/restrictions) requires Device
 * Owner, and Device Owner is never anything but an explicit, manual,
 * one-way provisioning step (see docs/DEVICE_PROVISIONING.md).
 */
interface KioskManager {
    val isDeviceOwner: Boolean

    /** Live Lock Task state — for operator-facing diagnostics, not decision logic. */
    fun isLockTaskActive(context: Context): Boolean

    /** No-ops (safely) unless [isDeviceOwner]. */
    fun startLockTask(activity: Activity)

    /** The only way Lock Task Mode is ever released — see `AppNavigation`'s dev-only exit action. */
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

    override fun isLockTaskActive(context: Context): Boolean {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return activityManager.lockTaskModeState != ActivityManager.LOCK_TASK_MODE_NONE
    }

    override fun startLockTask(activity: Activity) {
        if (!isDeviceOwner) {
            Log.i(TAG, "startLockTask requested but not device-owner-provisioned; not attempted (Normal/Launcher)")
            return
        }
        try {
            val admin = ComponentName(context, SignoraDeviceAdminReceiver::class.java)
            devicePolicyManager.setLockTaskPackages(admin, arrayOf(context.packageName))

            // Default Lock Task (no features enabled) already blocks Home,
            // Recents, Notifications and Overview entirely. SYSTEM_INFO is
            // the one addition: it keeps the status-bar clock/system info
            // visible for an operator glancing at the box — it does not
            // expose the notification shade or quick settings, so it adds
            // no escape route.
            devicePolicyManager.setLockTaskFeatures(admin, DevicePolicyManager.LOCK_TASK_FEATURE_SYSTEM_INFO)

            // DISALLOW_SAFE_BOOT: Safe Mode disables all third-party apps,
            // which would otherwise drop straight to the system launcher —
            // the single most common way to bypass a kiosk launcher/Lock
            // Task entirely. DISALLOW_FACTORY_RESET: defense in depth for
            // any factory-reset path that doesn't go through Settings (which
            // Lock Task already makes unreachable). Both are automatically
            // cleared by Android when Device Owner is removed.
            devicePolicyManager.addUserRestriction(admin, UserManager.DISALLOW_SAFE_BOOT)
            devicePolicyManager.addUserRestriction(admin, UserManager.DISALLOW_FACTORY_RESET)

            activity.startLockTask()
        } catch (e: IllegalStateException) {
            Log.w(TAG, "startLockTask failed (already locked, or activity not resumed)", e)
        } catch (e: SecurityException) {
            Log.w(TAG, "startLockTask setup failed", e)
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
