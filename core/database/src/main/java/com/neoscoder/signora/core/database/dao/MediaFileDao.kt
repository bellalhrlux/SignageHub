package com.neoscoder.signora.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.neoscoder.signora.core.database.entity.MediaFileEntity
import com.neoscoder.signora.core.model.DownloadStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface MediaFileDao {
    @Query("SELECT * FROM media_files")
    fun observeAll(): Flow<List<MediaFileEntity>>

    @Query("SELECT * FROM media_files WHERE id = :id")
    suspend fun getById(id: String): MediaFileEntity?

    // @Upsert (not @Insert(onConflict = REPLACE)): REPLACE makes SQLite
    // physically delete-then-reinsert the conflicting row, which fires
    // ON DELETE CASCADE on ContentEntity (its FK child) even though the row
    // "looks" unchanged. @Upsert does a real UPDATE for existing rows.
    @Upsert
    suspend fun upsertAll(mediaFiles: List<MediaFileEntity>)

    @Upsert
    suspend fun upsert(mediaFile: MediaFileEntity)

    @Query("DELETE FROM media_files WHERE id NOT IN (:keepIds)")
    suspend fun deleteNotIn(keepIds: Set<String>)

    @Query("UPDATE media_files SET localPath = NULL, downloadStatus = :status")
    suspend fun clearAllDownloads(status: DownloadStatus)
}
