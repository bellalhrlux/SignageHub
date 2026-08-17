package com.neoscoder.signora.core.network.dto

import kotlinx.serialization.Serializable

/**
 * Wire shape for a remote command. Dispatch/handling lives at the domain
 * boundary (`core.model.DeviceCommandHandler`) — see `sync`'s
 * `DefaultDeviceCommandHandler` and `HeartbeatWorker` for how these are
 * mapped, executed, and acknowledged.
 */
@Serializable
data class CommandDto(
    val id: String,
    val type: String,
    val issuedAt: Long,
)

@Serializable
data class CommandAckRequestDto(
    val commandId: String,
    val success: Boolean,
    val message: String? = null,
)
