package com.neoscoder.signora.core.model

data class Device(
    val id: String,
    val organizationId: String?,
    val name: String?,
    val status: DeviceStatus,
    val registeredAt: Long?,
    val lastSyncAt: Long?,
)
