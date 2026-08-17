package com.neoscoder.signora.feature.signage.domain

import com.neoscoder.signora.core.media.SignageMediaItem
import com.neoscoder.signora.core.model.Content
import com.neoscoder.signora.core.model.ContentType
import com.neoscoder.signora.core.model.DownloadStatus
import com.neoscoder.signora.core.model.MediaFile
import com.neoscoder.signora.core.model.Playlist
import javax.inject.Inject

/**
 * Resolves a [Playlist] to the media that can actually be played right now.
 * Disabled items and anything not yet downloaded locally are skipped safely
 * rather than handed to the player, per the spec's invalid-content handling.
 */
class PlayableItemsResolver @Inject constructor() {

    fun resolve(
        playlist: Playlist,
        contentById: Map<String, Content>,
        mediaFileById: Map<String, MediaFile>,
    ): List<SignageMediaItem> =
        playlist.items
            .filter { it.enabled }
            .mapNotNull { item ->
                val content = contentById[item.contentId] ?: return@mapNotNull null
                val mediaFile = mediaFileById[content.mediaFileId] ?: return@mapNotNull null
                val localPath = mediaFile.localPath
                if (mediaFile.downloadStatus != DownloadStatus.READY || localPath == null) {
                    return@mapNotNull null
                }
                SignageMediaItem(
                    id = item.id,
                    uri = localPath,
                    isImage = content.type == ContentType.IMAGE,
                    imageDurationMillis = item.durationOverrideMillis ?: content.durationOverrideMillis,
                )
            }
}
