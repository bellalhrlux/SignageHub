package com.neoscoder.signora.core.network.remote

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.SyncManifestDto

interface SyncRemoteDataSource {
    suspend fun getManifest(): AppResult<SyncManifestDto>
    suspend fun ackCommand(request: CommandAckRequestDto): AppResult<Unit>
}
