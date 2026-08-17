package com.neoscoder.signora.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.neoscoder.signora.core.model.ScheduleType

@Entity(
    tableName = "schedules",
    foreignKeys = [
        ForeignKey(
            entity = PlaylistEntity::class,
            parentColumns = ["id"],
            childColumns = ["playlistId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("playlistId")],
)
data class ScheduleEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: ScheduleType,
    val startMinuteOfDay: Int,
    val endMinuteOfDay: Int,
    val playlistId: String,
    val daysOfWeekMask: Int?,
    val enabled: Boolean,
)
