package com.neoscoder.signora.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.neoscoder.signora.core.database.entity.AppConfigEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppConfigDao {
    @Query("SELECT * FROM app_config WHERE id = '${AppConfigEntity.SINGLETON_ID}'")
    fun observe(): Flow<AppConfigEntity?>

    @Upsert
    suspend fun upsert(config: AppConfigEntity)
}
