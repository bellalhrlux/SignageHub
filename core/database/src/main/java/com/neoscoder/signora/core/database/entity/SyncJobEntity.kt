package com.neoscoder.signora.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.neoscoder.signora.core.model.SyncStatus

/**
 * Persistence for sync run history. No repository/business logic reads or
 * writes this yet — the sync engine that owns it is built in Phase 4.
 */
@Entity(tableName = "sync_jobs")
data class SyncJobEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val status: SyncStatus,
    val startedAt: Long,
    val finishedAt: Long?,
    val errorMessage: String?,
)
