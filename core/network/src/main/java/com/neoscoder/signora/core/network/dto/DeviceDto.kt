package com.neoscoder.signora.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class DeviceRegisterRequestDto(
    val pairingCode: String,
    val deviceModel: String,
    val installationId: String,
)

@Serializable
data class DeviceResponseDto(
    val id: String,
    val organizationId: String?,
    val name: String?,
    val status: String,
    val registeredAt: Long?,
    val authToken: String?,
)

@Serializable
data class HeartbeatRequestDto(
    val currentContentId: String?,
    val appVersion: String,
)

@Serializable
data class HeartbeatResponseDto(
    val acknowledgedAt: Long,
    val pendingCommands: List<CommandDto>,
)
