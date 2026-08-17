package com.neoscoder.signora.feature.diagnostics.domain

import com.neoscoder.signora.core.model.Playlist

/**
 * Which playlist is "current" is derived from what's actually playing right
 * now, not by re-running `feature:signage`'s schedule-matching resolver —
 * simpler, and can't drift from what's genuinely on screen.
 *
 * Matched by [PlaylistItem.id], not `contentId`: `PlayableItemsResolver` sets
 * `SignageMediaItem.id = item.id` (the playlist item's own id), so that's
 * what the player's current-item id actually is.
 */
fun findPlaylistNameForContent(playlists: List<Playlist>, currentItemId: String?): String? {
    if (currentItemId == null) return null
    return playlists.firstOrNull { playlist -> playlist.items.any { it.id == currentItemId } }?.name
}
