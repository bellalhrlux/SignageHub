package com.neoscoder.signora.core.device

import android.app.admin.DeviceAdminReceiver

/**
 * Required infrastructure for `adb shell dpm set-device-owner` to have a
 * component to designate — see docs/DEVICE_PROVISIONING.md. This class does
 * nothing itself; [KioskManager] reads device-owner status via
 * `DevicePolicyManager` rather than through admin callbacks here.
 */
class SignoraDeviceAdminReceiver : DeviceAdminReceiver()
