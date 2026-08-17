package com.neoscoder.signora.core.model

/**
 * Point-in-time device telemetry. Reported live by DeviceHealthManager
 * (Phase 6) rather than persisted — there is no Room entity for this.
 */
data class DeviceHealth(
    val deviceId: String,
    val appVersion: String,
    val androidVersion: String,
    val deviceModel: String,
    val availableStorageBytes: Long,
    val networkConnected: Boolean,
    val uptimeMillis: Long,
    val currentContentId: String?,
    val lastSuccessfulSyncAt: Long?,
    val lastError: String?,
)
