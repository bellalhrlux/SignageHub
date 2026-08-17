package com.neoscoder.signora.core.device

import android.os.Build
import javax.inject.Inject

/**
 * Read-only static device info. Kiosk mode, boot handling, and health
 * reporting (DeviceHealthManager, KioskManager, BootManager) are built on
 * top of this module in later phases.
 */
interface DeviceInfoProvider {
    val manufacturer: String
    val model: String
    val androidVersion: String
    val sdkInt: Int
}

class AndroidDeviceInfoProvider @Inject constructor() : DeviceInfoProvider {
    override val manufacturer: String = Build.MANUFACTURER
    override val model: String = Build.MODEL
    override val androidVersion: String = Build.VERSION.RELEASE
    override val sdkInt: Int = Build.VERSION.SDK_INT
}
