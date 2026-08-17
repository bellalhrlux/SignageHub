package com.neoscoder.signora.core.model.repository

import com.neoscoder.signora.core.model.SyncJob
import com.neoscoder.signora.core.model.SyncStatus
import kotlinx.coroutines.flow.Flow

interface SyncRepository {
    fun observeLatestJob(): Flow<SyncJob?>
    suspend fun recordJobStart(startedAt: Long): Long
    suspend fun recordJobResult(id: Long, status: SyncStatus, finishedAt: Long, errorMessage: String?)
}
