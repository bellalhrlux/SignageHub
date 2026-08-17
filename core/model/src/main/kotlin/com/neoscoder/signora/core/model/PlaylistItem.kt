package com.neoscoder.signora.core.model

data class PlaylistItem(
    val id: String,
    val playlistId: String,
    val contentId: String,
    val position: Int,
    val durationOverrideMillis: Long?,
    val enabled: Boolean,
)
