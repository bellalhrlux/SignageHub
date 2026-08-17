package com.neoscoder.signora.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.neoscoder.signora.core.database.entity.ContentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ContentDao {
    @Query("SELECT * FROM content")
    fun observeAll(): Flow<List<ContentEntity>>

    // @Upsert, not @Insert(onConflict = REPLACE) — see MediaFileDao for why:
    // REPLACE's delete-then-reinsert would cascade-delete PlaylistItemEntity
    // rows (its FK child) on every re-sync, even when content didn't change.
    @Upsert
    suspend fun upsertAll(content: List<ContentEntity>)

    @Query("DELETE FROM content WHERE id NOT IN (:keepIds)")
    suspend fun deleteNotIn(keepIds: Set<String>)
}
