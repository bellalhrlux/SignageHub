package com.neoscoder.signora.core.model.repository

import com.neoscoder.signora.core.model.AppConfig
import kotlinx.coroutines.flow.Flow

interface AppConfigRepository {
    fun observeConfig(): Flow<AppConfig>
    suspend fun updateConfig(config: AppConfig)
}
