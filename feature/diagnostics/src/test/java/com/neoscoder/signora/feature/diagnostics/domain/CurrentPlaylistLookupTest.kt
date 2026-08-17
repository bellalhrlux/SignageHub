package com.neoscoder.signora.feature.diagnostics.domain

import com.neoscoder.signora.core.model.Playlist
import com.neoscoder.signora.core.model.PlaylistItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CurrentPlaylistLookupTest {

    private fun playlist(id: String, name: String, contentIds: List<String>) = Playlist(
        id = id,
        name = name,
        repeat = true,
        updatedAt = 0,
        items = contentIds.mapIndexed { index, contentId ->
            PlaylistItem("$id-item-$index", id, contentId, position = index, durationOverrideMillis = null, enabled = true)
        },
    )

    @Test
    fun `finds the playlist containing the currently-playing item`() {
        val playlists = listOf(
            playlist("p1", "Morning", listOf("content-a", "content-b")),
            playlist("p2", "Evening", listOf("content-c")),
        )

        assertEquals("Evening", findPlaylistNameForContent(playlists, "p2-item-0"))
        assertEquals("Morning", findPlaylistNameForContent(playlists, "p1-item-1"))
    }

    @Test
    fun `returns null when nothing is currently playing`() {
        val playlists = listOf(playlist("p1", "Morning", listOf("content-a")))

        assertNull(findPlaylistNameForContent(playlists, null))
    }

    @Test
    fun `returns null when the playing item isn't in any playlist`() {
        val playlists = listOf(playlist("p1", "Morning", listOf("content-a")))

        assertNull(findPlaylistNameForContent(playlists, "unknown-item"))
    }
}
