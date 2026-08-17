package com.neoscoder.signora.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Single-row table — [id] is always [SINGLETON_ID].
 */
@Entity(tableName = "app_config")
data class AppConfigEntity(
    @PrimaryKey val id: String = SINGLETON_ID,
    val minSyncIntervalMinutes: Int,
    val heartbeatIntervalMinutes: Int,
    val updatedAt: Long,
) {
    companion object {
        const val SINGLETON_ID = "app_config"
    }
}
