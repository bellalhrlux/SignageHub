package com.neoscoder.signora.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.neoscoder.signora.core.database.entity.SyncJobEntity
import com.neoscoder.signora.core.model.SyncStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface SyncJobDao {
    @Query("SELECT * FROM sync_jobs ORDER BY startedAt DESC LIMIT 1")
    fun observeLatest(): Flow<SyncJobEntity?>

    @Insert
    suspend fun insert(job: SyncJobEntity): Long

    @Query("UPDATE sync_jobs SET status = :status, finishedAt = :finishedAt, errorMessage = :errorMessage WHERE id = :id")
    suspend fun updateResult(id: Long, status: SyncStatus, finishedAt: Long, errorMessage: String?)
}
