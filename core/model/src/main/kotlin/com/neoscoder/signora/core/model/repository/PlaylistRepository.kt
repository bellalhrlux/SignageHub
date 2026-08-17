package com.neoscoder.signora.core.model.repository

import com.neoscoder.signora.core.model.Playlist
import kotlinx.coroutines.flow.Flow

interface PlaylistRepository {
    fun observePlaylists(): Flow<List<Playlist>>
    fun observePlaylist(playlistId: String): Flow<Playlist?>
    suspend fun upsertPlaylist(playlist: Playlist)

    /** Removes any locally-stored playlist not in [keepIds] (items cascade). */
    suspend fun pruneExcept(keepIds: Set<String>)
}
