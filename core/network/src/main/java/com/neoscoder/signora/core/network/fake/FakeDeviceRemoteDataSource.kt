package com.neoscoder.signora.core.network.fake

import com.neoscoder.signora.core.model.AppError
import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.DeviceRegisterRequestDto
import com.neoscoder.signora.core.network.dto.DeviceResponseDto
import com.neoscoder.signora.core.network.dto.HeartbeatRequestDto
import com.neoscoder.signora.core.network.dto.HeartbeatResponseDto
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource
import javax.inject.Inject

class FakeDeviceRemoteDataSource @Inject constructor(
    private val backend: FakeBackendData,
) : DeviceRemoteDataSource {

    override suspend fun register(request: DeviceRegisterRequestDto): AppResult<DeviceResponseDto> {
        backend.simulateLatency()
        backend.nextDeviceCallError()?.let { return it.toAppResult() }
        return AppResult.Success(
            DeviceResponseDto(
                id = "demo-device",
                organizationId = null,
                name = "Signora Demo Device",
                status = "REGISTERED",
                registeredAt = 0,
                authToken = "fake-token-${request.pairingCode}",
            ),
        )
    }

    override suspend fun getMe(): AppResult<DeviceResponseDto> {
        backend.simulateLatency()
        backend.nextDeviceCallError()?.let { return it.toAppResult() }
        return AppResult.Success(
            DeviceResponseDto(
                id = "demo-device",
                organizationId = null,
                name = "Signora Demo Device",
                status = "REGISTERED",
                registeredAt = 0,
                authToken = null,
            ),
        )
    }

    override suspend fun heartbeat(request: HeartbeatRequestDto): AppResult<HeartbeatResponseDto> {
        backend.simulateLatency()
        backend.nextDeviceCallError()?.let { return it.toAppResult() }
        return AppResult.Success(HeartbeatResponseDto(acknowledgedAt = 0, pendingCommands = backend.heartbeatCommands()))
    }

    override suspend fun acknowledgeCommand(request: CommandAckRequestDto): AppResult<Unit> {
        backend.simulateLatency()
        backend.nextDeviceCallError()?.let { return it.toAppResult() }
        backend.acknowledgeCommand(request.commandId)
        return AppResult.Success(Unit)
    }

    private fun <T> FakeBackendData.DeviceCallError.toAppResult(): AppResult<T> = AppResult.Error(
        when (this) {
            FakeBackendData.DeviceCallError.UNAUTHORIZED -> AppError.UnauthorizedError("Simulated auth failure")
            FakeBackendData.DeviceCallError.NETWORK -> AppError.NetworkError("Simulated network failure")
        },
    )
}
