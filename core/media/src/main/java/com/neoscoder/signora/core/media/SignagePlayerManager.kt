package com.neoscoder.signora.core.media

import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Drives the shared [ExoPlayer] instance for the signage screen: builds a
 * Media3 playlist from [SignageMediaItem]s, handles looping, and skips to the
 * next item on playback error rather than crashing or getting stuck.
 */
interface SignagePlayerManager {
    val player: Player
    val state: StateFlow<SignagePlayerState>

    fun setPlaylist(items: List<SignageMediaItem>, repeat: Boolean)
    fun play()
    fun pause()
    fun next()
    fun previous()
}

@Singleton
@UnstableApi
class SignagePlayerManagerImpl @Inject constructor(
    private val exoPlayer: ExoPlayer,
) : SignagePlayerManager {

    override val player: Player get() = exoPlayer

    private val _state = MutableStateFlow(SignagePlayerState(null, -1, false, null))
    override val state: StateFlow<SignagePlayerState> = _state.asStateFlow()

    private var items: List<SignageMediaItem> = emptyList()
    private var consecutiveFailures = 0

    init {
        exoPlayer.addListener(
            object : Player.Listener {
                override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                    if (reason == Player.MEDIA_ITEM_TRANSITION_REASON_AUTO ||
                        reason == Player.MEDIA_ITEM_TRANSITION_REASON_REPEAT
                    ) {
                        consecutiveFailures = 0
                    }
                    updateState()
                }

                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    updateState(isPlaying = isPlaying)
                }

                override fun onPlayerError(error: PlaybackException) {
                    consecutiveFailures++
                    val failedItem = currentItemOrNull()

                    if (consecutiveFailures >= items.size) {
                        _state.value = _state.value.copy(
                            isPlaying = false,
                            error = PlaybackError.NoPlayableContent,
                        )
                        exoPlayer.stop()
                        return
                    }

                    _state.value = _state.value.copy(
                        error = failedItem?.let { PlaybackError.ItemFailed(it, error.message) },
                    )

                    if (exoPlayer.hasNextMediaItem()) {
                        exoPlayer.seekToNextMediaItem()
                        exoPlayer.prepare()
                        exoPlayer.play()
                    } else {
                        exoPlayer.stop()
                    }
                }
            },
        )
    }

    override fun setPlaylist(items: List<SignageMediaItem>, repeat: Boolean) {
        this.items = items
        consecutiveFailures = 0

        if (items.isEmpty()) {
            exoPlayer.stop()
            exoPlayer.clearMediaItems()
            _state.value = SignagePlayerState(null, -1, isPlaying = false, error = PlaybackError.NoPlayableContent)
            return
        }

        exoPlayer.setMediaItems(items.map { it.toMediaItem() })
        exoPlayer.repeatMode = if (repeat) Player.REPEAT_MODE_ALL else Player.REPEAT_MODE_OFF
        exoPlayer.prepare()
        exoPlayer.play()
        updateState()
    }

    override fun play() = exoPlayer.play()
    override fun pause() = exoPlayer.pause()
    override fun next() = exoPlayer.seekToNextMediaItem()
    override fun previous() = exoPlayer.seekToPreviousMediaItem()

    private fun currentItemOrNull(): SignageMediaItem? = items.getOrNull(exoPlayer.currentMediaItemIndex)

    private fun updateState(isPlaying: Boolean = exoPlayer.isPlaying) {
        _state.value = SignagePlayerState(
            currentItem = currentItemOrNull(),
            currentIndex = exoPlayer.currentMediaItemIndex,
            isPlaying = isPlaying,
            error = null,
        )
    }

    private fun SignageMediaItem.toMediaItem(): MediaItem {
        val builder = MediaItem.Builder().setUri(uri)
        if (isImage) {
            builder.setImageDurationMs(imageDurationMillis ?: DEFAULT_IMAGE_DURATION_MS)
        }
        return builder.build()
    }

    private companion object {
        const val DEFAULT_IMAGE_DURATION_MS = 8_000L
    }
}
