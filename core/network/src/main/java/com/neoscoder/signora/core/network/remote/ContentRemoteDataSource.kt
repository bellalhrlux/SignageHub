package com.neoscoder.signora.core.network.remote

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.ContentDto
import com.neoscoder.signora.core.network.dto.MediaFileDto

interface ContentRemoteDataSource {
    suspend fun getContent(): AppResult<List<ContentDto>>
    suspend fun getMediaFiles(): AppResult<List<MediaFileDto>>
}
