package com.neoscoder.signora.feature.diagnostics

data class DiagnosticsUiState(
    val deviceId: String? = null,
    val registrationStatus: String = "Unregistered",
    val networkConnected: Boolean = false,
    val availableStorageBytes: Long = 0,
    val appVersion: String = "",
    val androidVersion: String = "",
    val deviceModel: String = "",
    val lastSyncAt: Long? = null,
    val lastSyncStatus: String? = null,
    val currentPlaylistName: String? = null,
    val currentContentId: String? = null,
    val lastError: String? = null,
    val isDeviceOwner: Boolean = false,
    val isLockTaskActive: Boolean = false,
)
