package com.neoscoder.signora.core.media

sealed class PlaybackError {
    data class ItemFailed(val item: SignageMediaItem, val message: String?) : PlaybackError()

    /** A full cycle through the playlist produced zero successful plays. */
    data object NoPlayableContent : PlaybackError()
}

data class SignagePlayerState(
    val currentItem: SignageMediaItem?,
    val currentIndex: Int,
    val isPlaying: Boolean,
    val error: PlaybackError?,
)
