package com.neoscoder.signora.core.network.remote

import com.neoscoder.signora.core.model.AppResult
import com.neoscoder.signora.core.network.dto.CommandAckRequestDto
import com.neoscoder.signora.core.network.dto.DeviceRegisterRequestDto
import com.neoscoder.signora.core.network.dto.DeviceResponseDto
import com.neoscoder.signora.core.network.dto.HeartbeatRequestDto
import com.neoscoder.signora.core.network.dto.HeartbeatResponseDto

interface DeviceRemoteDataSource {
    suspend fun register(request: DeviceRegisterRequestDto): AppResult<DeviceResponseDto>
    suspend fun getMe(): AppResult<DeviceResponseDto>
    suspend fun heartbeat(request: HeartbeatRequestDto): AppResult<HeartbeatResponseDto>
    suspend fun acknowledgeCommand(request: CommandAckRequestDto): AppResult<Unit>
}
