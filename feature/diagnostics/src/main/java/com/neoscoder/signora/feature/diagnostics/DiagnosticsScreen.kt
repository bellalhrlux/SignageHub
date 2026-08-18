package com.neoscoder.signora.feature.diagnostics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.tv.material3.Button
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import java.time.Instant
import java.time.format.DateTimeFormatter

/**
 * Internal/admin screen reached via the kiosk admin-access escape (long-press
 * OK/Select). Otherwise read-only — the only interactive element is the
 * dev-only "Exit Kiosk" action, which is compiled out entirely in release
 * builds by the caller ([showExitKioskAction] is always `BuildConfig.DEBUG`
 * from `app`'s `AppNavigation`, never derived here).
 */
@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun DiagnosticsScreen(
    modifier: Modifier = Modifier,
    showExitKioskAction: Boolean = false,
    onExitKiosk: () -> Unit = {},
    viewModel: DiagnosticsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(text = "Diagnostics")
            DiagnosticsRow("Device ID", uiState.deviceId ?: "—")
            DiagnosticsRow("Registration status", uiState.registrationStatus)
            DiagnosticsRow("Network", if (uiState.networkConnected) "Connected" else "Offline")
            DiagnosticsRow("Available storage", formatBytes(uiState.availableStorageBytes))
            DiagnosticsRow("App version", uiState.appVersion)
            DiagnosticsRow("Android version", uiState.androidVersion)
            DiagnosticsRow("Device model", uiState.deviceModel)
            DiagnosticsRow("Last sync", formatTimestamp(uiState.lastSyncAt))
            DiagnosticsRow("Last sync status", uiState.lastSyncStatus ?: "—")
            DiagnosticsRow("Current playlist", uiState.currentPlaylistName ?: "—")
            DiagnosticsRow("Current content", uiState.currentContentId ?: "—")
            DiagnosticsRow("Last error", uiState.lastError ?: "None")
            DiagnosticsRow("Device Owner", if (uiState.isDeviceOwner) "Yes" else "No")
            DiagnosticsRow("Lock task active", if (uiState.isLockTaskActive) "Yes" else "No")

            if (showExitKioskAction) {
                Button(onClick = onExitKiosk) {
                    Text(text = "Exit Kiosk (Dev)")
                }
            }
        }
    }
}

@Composable
private fun DiagnosticsRow(label: String, value: String) {
    Text(text = "$label: $value")
}

private fun formatBytes(bytes: Long): String {
    if (bytes <= 0) return "—"
    val megabytes = bytes / (1024.0 * 1024.0)
    return "%.1f MB".format(megabytes)
}

private fun formatTimestamp(epochMillis: Long?): String {
    if (epochMillis == null || epochMillis == 0L) return "Never"
    return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(
        Instant.ofEpochMilli(epochMillis).atZone(java.time.ZoneId.systemDefault()),
    )
}
