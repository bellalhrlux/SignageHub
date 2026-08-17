package com.neoscoder.signora.feature.signage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.Player
import com.neoscoder.signora.core.common.TimeProvider
import com.neoscoder.signora.core.media.SignageMediaItem
import com.neoscoder.signora.core.media.SignagePlayerManager
import com.neoscoder.signora.core.model.repository.ContentRepository
import com.neoscoder.signora.core.model.repository.PlaylistRepository
import com.neoscoder.signora.core.model.repository.ScheduleRepository
import com.neoscoder.signora.feature.signage.domain.ActivePlaylistResolver
import com.neoscoder.signora.feature.signage.domain.PlayableItemsResolver
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Resolves "what should be playing right now" from schedules/playlists/content
 * and drives [SignagePlayerManager] accordingly. Re-evaluated whenever the
 * underlying data changes, and on a periodic tick to catch pure time-based
 * schedule transitions with no data change.
 */
@HiltViewModel
class SignageViewModel @Inject constructor(
    scheduleRepository: ScheduleRepository,
    playlistRepository: PlaylistRepository,
    contentRepository: ContentRepository,
    private val timeProvider: TimeProvider,
    private val activePlaylistResolver: ActivePlaylistResolver,
    private val playableItemsResolver: PlayableItemsResolver,
    private val signagePlayerManager: SignagePlayerManager,
) : ViewModel() {

    val player: Player get() = signagePlayerManager.player

    private var lastAppliedItems: List<SignageMediaItem>? = null
    private var lastAppliedRepeat: Boolean? = null

    private val tick = flow {
        while (true) {
            emit(Unit)
            delay(TICK_INTERVAL_MILLIS)
        }
    }

    val uiState: StateFlow<SignageUiState> = combine(
        scheduleRepository.observeSchedules(),
        playlistRepository.observePlaylists(),
        contentRepository.observeContent(),
        contentRepository.observeMediaFiles(),
        tick,
    ) { schedules, playlists, content, mediaFiles, _ ->
        val activePlaylist = activePlaylistResolver.resolve(schedules, playlists, timeProvider.now())
            ?: return@combine applyPlaylist(emptyList(), repeat = false, emptyStatusMessage = "No content scheduled")

        val playableItems = playableItemsResolver.resolve(
            playlist = activePlaylist,
            contentById = content.associateBy { it.id },
            mediaFileById = mediaFiles.associateBy { it.id },
        )

        applyPlaylist(playableItems, repeat = activePlaylist.repeat, emptyStatusMessage = "No playable content available")
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), SignageUiState())

    /** Only pushes to the player when the resolved playlist actually changed, to avoid restarting playback on every tick. */
    private fun applyPlaylist(items: List<SignageMediaItem>, repeat: Boolean, emptyStatusMessage: String): SignageUiState {
        if (items != lastAppliedItems || repeat != lastAppliedRepeat) {
            signagePlayerManager.setPlaylist(items, repeat)
            lastAppliedItems = items
            lastAppliedRepeat = repeat
        }
        return if (items.isEmpty()) {
            SignageUiState(hasPlayableContent = false, statusMessage = emptyStatusMessage)
        } else {
            SignageUiState(hasPlayableContent = true, statusMessage = null)
        }
    }

    private companion object {
        const val TICK_INTERVAL_MILLIS = 30_000L
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}
