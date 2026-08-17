package com.neoscoder.signora.core.model

data class Content(
    val id: String,
    val name: String,
    val type: ContentType,
    val mediaFileId: String,
    val durationOverrideMillis: Long?,
    val version: Int,
    val updatedAt: Long,
)
