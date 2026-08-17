package com.neoscoder.signora.core.model

data class MediaFile(
    val id: String,
    val remoteUrl: String,
    val localPath: String?,
    val version: Int,
    val checksum: String?,
    val sizeBytes: Long,
    val downloadStatus: DownloadStatus,
    val lastUpdatedAt: Long,
)
