package com.neoscoder.signora.core.device

import android.content.Context
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.StatFs
import android.os.SystemClock
import com.neoscoder.signora.core.model.DeviceHealth
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/**
 * Reads only what only the platform can answer — storage/network/uptime/app
 * version, plus the existing [DeviceInfoProvider] for model/Android version.
 * Domain-sourced fields (deviceId, currentContentId, lastSuccessfulSyncAt,
 * lastError) are left blank here on purpose, so this stays a thin platform
 * reader with no `core:model` repository dependency — callers `.copy(...)`
 * those in from whatever they already have.
 */
interface DeviceHealthManager {
    fun snapshot(): DeviceHealth
}

class AndroidDeviceHealthManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val deviceInfoProvider: DeviceInfoProvider,
) : DeviceHealthManager {

    override fun snapshot(): DeviceHealth = DeviceHealth(
        deviceId = "",
        appVersion = appVersion(),
        androidVersion = deviceInfoProvider.androidVersion,
        deviceModel = deviceInfoProvider.model,
        availableStorageBytes = availableStorageBytes(),
        networkConnected = isNetworkConnected(),
        uptimeMillis = SystemClock.elapsedRealtime(),
        currentContentId = null,
        lastSuccessfulSyncAt = null,
        lastError = null,
    )

    private fun appVersion(): String = try {
        @Suppress("DEPRECATION")
        context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "unknown"
    } catch (e: PackageManager.NameNotFoundException) {
        "unknown"
    }

    private fun availableStorageBytes(): Long =
        StatFs(context.filesDir.absolutePath).availableBytes

    private fun isNetworkConnected(): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
