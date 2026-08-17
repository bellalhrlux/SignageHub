package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.ContentDto
import com.neoscoder.signora.core.network.dto.MediaFileDto
import com.neoscoder.signora.core.network.remote.ContentRemoteDataSource
import javax.inject.Inject

class FakeContentRemoteDataSource @Inject constructor(
    private val backend: FakeBackendData,
) : ContentRemoteDataSource {

    override suspend fun getContent(): AppResult<List<ContentDto>> {
        backend.simulateLatency()
        return AppResult.Success(backend.content())
    }

    override suspend fun getMediaFiles(): AppResult<List<MediaFileDto>> {
        backend.simulateLatency()
        return AppResult.Success(backend.mediaFiles())
    }
}
