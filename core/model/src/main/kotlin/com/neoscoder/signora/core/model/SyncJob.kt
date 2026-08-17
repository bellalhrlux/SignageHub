package com.neoscoder.signora.core.model

data class SyncJob(
    val id: Long,
    val status: SyncStatus,
    val startedAt: Long,
    val finishedAt: Long?,
    val errorMessage: String?,
)
