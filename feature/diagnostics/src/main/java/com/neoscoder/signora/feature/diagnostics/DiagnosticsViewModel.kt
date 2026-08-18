package com.neoscoder.signora.feature.diagnostics

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neoscoder.signora.core.device.DeviceHealthManager
import com.neoscoder.signora.core.device.KioskManager
import com.neoscoder.signora.core.media.SignagePlayerManager
import com.neoscoder.signora.core.model.repository.DeviceRepository
import com.neoscoder.signora.core.model.repository.PlaylistRepository
import com.neoscoder.signora.core.model.repository.SyncRepository
import com.neoscoder.signora.feature.diagnostics.domain.findPlaylistNameForContent
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DiagnosticsViewModel @Inject constructor(
    @ApplicationContext context: Context,
    deviceRepository: DeviceRepository,
    syncRepository: SyncRepository,
    playlistRepository: PlaylistRepository,
    signagePlayerManager: SignagePlayerManager,
    deviceHealthManager: DeviceHealthManager,
    kioskManager: KioskManager,
) : ViewModel() {

    // Storage/network/uptime aren't naturally a Flow source — same ticker
    // pattern as SignageViewModel's schedule-transition tick. Also doubles
    // as the tick for kiosk state (Device Owner / Lock Task), which are
    // likewise plain synchronous reads, not Flow sources.
    private val healthTicker = flow {
        while (true) {
            emit(deviceHealthManager.snapshot())
            delay(TICK_INTERVAL_MILLIS)
        }
    }

    val uiState: StateFlow<DiagnosticsUiState> = combine(
        deviceRepository.observeDevice(),
        syncRepository.observeLatestJob(),
        playlistRepository.observePlaylists(),
        signagePlayerManager.state,
        healthTicker,
    ) { device, syncJob, playlists, playerState, health ->
        DiagnosticsUiState(
            deviceId = device?.id,
            registrationStatus = device?.status?.name ?: "Unregistered",
            networkConnected = health.networkConnected,
            availableStorageBytes = health.availableStorageBytes,
            appVersion = health.appVersion,
            androidVersion = health.androidVersion,
            deviceModel = health.deviceModel,
            lastSyncAt = syncJob?.finishedAt,
            lastSyncStatus = syncJob?.status?.name,
            currentPlaylistName = findPlaylistNameForContent(playlists, playerState.currentItem?.id),
            currentContentId = playerState.currentItem?.id,
            lastError = syncJob?.errorMessage,
            isDeviceOwner = kioskManager.isDeviceOwner,
            isLockTaskActive = kioskManager.isLockTaskActive(context),
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DiagnosticsUiState())

    private companion object {
        const val TICK_INTERVAL_MILLIS = 5_000L
    }
}
