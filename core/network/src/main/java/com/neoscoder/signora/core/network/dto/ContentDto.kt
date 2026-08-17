package com.neoscoder.signora.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class MediaFileDto(
    val id: String,
    val url: String,
    val version: Int,
    val checksum: String?,
    val sizeBytes: Long,
    val mimeType: String,
    val updatedAt: Long,
)

@Serializable
data class ContentDto(
    val id: String,
    val name: String,
    val type: String,
    val mediaFileId: String,
    val durationOverrideMillis: Long?,
    val version: Int,
    val updatedAt: Long,
)
