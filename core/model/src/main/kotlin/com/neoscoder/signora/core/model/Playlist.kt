package com.neoscoder.signora.core.model

/**
 * [items] is always sorted by [PlaylistItem.position].
 */
data class Playlist(
    val id: String,
    val name: String,
    val repeat: Boolean,
    val updatedAt: Long,
    val items: List<PlaylistItem>,
)
