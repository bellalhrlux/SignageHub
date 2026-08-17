package com.neoscoder.signora.core.data.repository

import com.neoscoder.signora.core.data.mapper.toDomain
import com.neoscoder.signora.core.data.mapper.toEntity
import com.neoscoder.signora.core.database.dao.AppConfigDao
import com.neoscoder.signora.core.model.AppConfig
import com.neoscoder.signora.core.model.repository.AppConfigRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AppConfigRepositoryImpl @Inject constructor(
    private val appConfigDao: AppConfigDao,
) : AppConfigRepository {
    override fun observeConfig(): Flow<AppConfig> =
        appConfigDao.observe().map { it?.toDomain() ?: DEFAULT_CONFIG }

    override suspend fun updateConfig(config: AppConfig) {
        appConfigDao.upsert(config.toEntity())
    }

    private companion object {
        // Only observed transiently before LocalDataSeeder writes the real row.
        val DEFAULT_CONFIG = AppConfig(
            minSyncIntervalMinutes = 15,
            heartbeatIntervalMinutes = 5,
            updatedAt = 0,
        )
    }
}
