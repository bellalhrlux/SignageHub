package com.neoscoder.signora.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class PlaylistItemDto(
    val id: String,
    val contentId: String,
    val position: Int,
    val durationOverrideMillis: Long?,
    val enabled: Boolean,
)

@Serializable
data class PlaylistDto(
    val id: String,
    val name: String,
    val repeat: Boolean,
    val updatedAt: Long,
    val items: List<PlaylistItemDto>,
)
