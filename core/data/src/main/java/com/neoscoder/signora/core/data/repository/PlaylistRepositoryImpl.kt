package com.neoscoder.signora.core.data.repository

import com.neoscoder.signora.core.data.mapper.toDomain
import com.neoscoder.signora.core.data.mapper.toEntity
import com.neoscoder.signora.core.database.dao.PlaylistDao
import com.neoscoder.signora.core.model.Playlist
import com.neoscoder.signora.core.model.repository.PlaylistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PlaylistRepositoryImpl @Inject constructor(
    private val playlistDao: PlaylistDao,
) : PlaylistRepository {
    override fun observePlaylists(): Flow<List<Playlist>> =
        playlistDao.observeAllWithItems().map { list -> list.map { it.toDomain() } }

    override fun observePlaylist(playlistId: String): Flow<Playlist?> =
        playlistDao.observeWithItems(playlistId).map { it?.toDomain() }

    override suspend fun upsertPlaylist(playlist: Playlist) {
        playlistDao.replacePlaylistWithItems(
            playlist = playlist.toEntity(),
            items = playlist.items.map { it.toEntity() },
        )
    }

    override suspend fun pruneExcept(keepIds: Set<String>) {
        playlistDao.deleteNotIn(keepIds)
    }
}
