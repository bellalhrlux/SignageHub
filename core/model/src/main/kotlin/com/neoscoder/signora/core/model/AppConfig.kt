package com.neoscoder.signora.core.model

data class AppConfig(
    val minSyncIntervalMinutes: Int,
    val heartbeatIntervalMinutes: Int,
    val updatedAt: Long,
)
