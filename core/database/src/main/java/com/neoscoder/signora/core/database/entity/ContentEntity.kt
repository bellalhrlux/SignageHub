package com.neoscoder.signora.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.neoscoder.signora.core.model.ContentType

@Entity(
    tableName = "content",
    foreignKeys = [
        ForeignKey(
            entity = MediaFileEntity::class,
            parentColumns = ["id"],
            childColumns = ["mediaFileId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("mediaFileId")],
)
data class ContentEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: ContentType,
    val mediaFileId: String,
    val durationOverrideMillis: Long?,
    val version: Int,
    val updatedAt: Long,
)
