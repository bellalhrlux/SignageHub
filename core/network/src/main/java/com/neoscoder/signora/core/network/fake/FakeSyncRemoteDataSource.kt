package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.SyncManifestDto
import com.neoscoder.signora.core.network.remote.SyncRemoteDataSource
import javax.inject.Inject

class FakeSyncRemoteDataSource @Inject constructor(
    private val backend: FakeBackendData,
) : SyncRemoteDataSource {

    override suspend fun getManifest(): AppResult<SyncManifestDto> {
        backend.simulateLatency()
        return AppResult.Success(SyncManifestDto(serverTimeMillis = 0, content = backend.pollManifest()))
    }

    override suspend fun ackCommand(request: CommandAckRequestDto): AppResult<Unit> {
        backend.simulateLatency()
        return AppResult.Success(Unit)
    }
}
