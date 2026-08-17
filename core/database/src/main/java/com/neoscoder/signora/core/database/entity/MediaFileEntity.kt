package com.neoscoder.signora.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.neoscoder.signora.core.model.DownloadStatus

@Entity(tableName = "media_files")
data class MediaFileEntity(
    @PrimaryKey val id: String,
    val remoteUrl: String,
    val localPath: String?,
    val version: Int,
    val checksum: String?,
    val sizeBytes: Long,
    val downloadStatus: DownloadStatus,
    val lastUpdatedAt: Long,
)
