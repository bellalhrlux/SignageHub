package com.neoscoder.signora.core.network.dto

import kotlinx.serialization.Serializable

/**
 * Lightweight per-content version/checksum pair — the manifest endpoint
 * exists so a client can cheaply detect what changed before fetching the
 * full /content payload.
 */
@Serializable
data class ContentVersionDto(
    val contentId: String,
    val version: Int,
    val checksum: String?,
)

@Serializable
data class SyncManifestDto(
    val serverTimeMillis: Long,
    val content: List<ContentVersionDto>,
)
