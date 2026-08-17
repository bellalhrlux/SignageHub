package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.PlaylistDto
import com.neoscoder.signora.core.network.remote.PlaylistRemoteDataSource
import javax.inject.Inject

class FakePlaylistRemoteDataSource @Inject constructor(
    private val backend: FakeBackendData,
) : PlaylistRemoteDataSource {
    override suspend fun getPlaylists(): AppResult<List<PlaylistDto>> {
        backend.simulateLatency()
        return AppResult.Success(backend.playlists())
    }
}
