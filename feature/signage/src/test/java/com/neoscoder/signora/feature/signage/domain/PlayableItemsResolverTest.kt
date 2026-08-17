package com.neoscoder.signora.feature.signage.domain

import com.neoscoder.signora.core.model.Content
import com.neoscoder.signora.core.model.ContentType
import com.neoscoder.signora.core.model.DownloadStatus
import com.neoscoder.signora.core.model.MediaFile
import com.neoscoder.signora.core.model.Playlist
import com.neoscoder.signora.core.model.PlaylistItem
import org.junit.Assert.assertEquals
import org.junit.Test

class PlayableItemsResolverTest {

    private val resolver = PlayableItemsResolver()

    @Test
    fun `skips disabled items, missing content, and not-yet-downloaded media, preserving order`() {
        val content = listOf(
            Content("content-ready", "Ready", ContentType.IMAGE, "media-ready", null, 1, 0),
            Content("content-pending", "Pending", ContentType.VIDEO, "media-pending", null, 1, 0),
        ).associateBy { it.id }

        val mediaFiles = listOf(
            MediaFile("media-ready", "https://cdn/ready.jpg", "asset:///ready.jpg", 1, null, 100, DownloadStatus.READY, 0),
            MediaFile("media-pending", "https://cdn/pending.mp4", null, 1, null, 100, DownloadStatus.PENDING, 0),
        ).associateBy { it.id }

        val playlist = Playlist(
            id = "playlist-1",
            name = "Test",
            repeat = true,
            updatedAt = 0,
            items = listOf(
                PlaylistItem("item-1", "playlist-1", "content-ready", position = 0, durationOverrideMillis = null, enabled = true),
                PlaylistItem("item-2", "playlist-1", "content-pending", position = 1, durationOverrideMillis = null, enabled = true), // not downloaded
                PlaylistItem("item-3", "playlist-1", "content-ready", position = 2, durationOverrideMillis = null, enabled = false), // disabled
                PlaylistItem("item-4", "playlist-1", "content-missing", position = 3, durationOverrideMillis = null, enabled = true), // no such content
                PlaylistItem("item-5", "playlist-1", "content-ready", position = 4, durationOverrideMillis = null, enabled = true),
            ),
        )

        val result = resolver.resolve(playlist, content, mediaFiles)

        assertEquals(listOf("item-1", "item-5"), result.map { it.id })
        assertEquals(listOf("asset:///ready.jpg", "asset:///ready.jpg"), result.map { it.uri })
        assertEquals(true, result.all { it.isImage })
    }
}
