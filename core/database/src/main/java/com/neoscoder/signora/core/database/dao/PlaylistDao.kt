package com.neoscoder.signora.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.neoscoder.signora.core.database.entity.PlaylistEntity
import com.neoscoder.signora.core.database.entity.PlaylistItemEntity
import com.neoscoder.signora.core.database.relation.PlaylistWithItemsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaylistDao {
    @Transaction
    @Query("SELECT * FROM playlists")
    fun observeAllWithItems(): Flow<List<PlaylistWithItemsEntity>>

    @Transaction
    @Query("SELECT * FROM playlists WHERE id = :playlistId")
    fun observeWithItems(playlistId: String): Flow<PlaylistWithItemsEntity?>

    // @Upsert, not @Insert(onConflict = REPLACE): REPLACE's delete-then-reinsert
    // would cascade-delete PlaylistItemEntity/ScheduleEntity rows (FK children
    // of a playlist) on every re-sync, even when the playlist didn't change.
    @Upsert
    suspend fun upsertPlaylist(playlist: PlaylistEntity)

    @Upsert
    suspend fun upsertItems(items: List<PlaylistItemEntity>)

    @Query("DELETE FROM playlist_items WHERE playlistId = :playlistId")
    suspend fun deleteItemsForPlaylist(playlistId: String)

    @Transaction
    suspend fun replacePlaylistWithItems(playlist: PlaylistEntity, items: List<PlaylistItemEntity>) {
        upsertPlaylist(playlist)
        deleteItemsForPlaylist(playlist.id)
        upsertItems(items)
    }

    /** Deletes playlists not in [keepIds]; their items cascade via the existing FK. */
    @Query("DELETE FROM playlists WHERE id NOT IN (:keepIds)")
    suspend fun deleteNotIn(keepIds: Set<String>)
}
