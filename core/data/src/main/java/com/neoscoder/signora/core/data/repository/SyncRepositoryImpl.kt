package com.neoscoder.signora.core.data.repository

import com.neoscoder.signora.core.data.mapper.toDomain
import com.neoscoder.signora.core.database.dao.SyncJobDao
import com.neoscoder.signora.core.database.entity.SyncJobEntity
import com.neoscoder.signora.core.model.SyncJob
import com.neoscoder.signora.core.model.SyncStatus
import com.neoscoder.signora.core.model.repository.SyncRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SyncRepositoryImpl @Inject constructor(
    private val syncJobDao: SyncJobDao,
) : SyncRepository {
    override fun observeLatestJob(): Flow<SyncJob?> =
        syncJobDao.observeLatest().map { it?.toDomain() }

    override suspend fun recordJobStart(startedAt: Long): Long =
        syncJobDao.insert(
            SyncJobEntity(status = SyncStatus.SYNCING, startedAt = startedAt, finishedAt = null, errorMessage = null),
        )

    override suspend fun recordJobResult(id: Long, status: SyncStatus, finishedAt: Long, errorMessage: String?) {
        syncJobDao.updateResult(id, status, finishedAt, errorMessage)
    }
}
