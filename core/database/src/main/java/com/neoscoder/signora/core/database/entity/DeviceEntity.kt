package com.neoscoder.signora.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.neoscoder.signora.core.model.DeviceStatus

@Entity(tableName = "devices")
data class DeviceEntity(
    @PrimaryKey val id: String,
    val organizationId: String?,
    val name: String?,
    val status: DeviceStatus,
    val registeredAt: Long?,
    val lastSyncAt: Long?,
)
