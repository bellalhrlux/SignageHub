package com.neoscoder.signora.core.model

data class PendingCommand(
    val id: String,
    val type: DeviceCommand,
    val issuedAt: Long,
)
