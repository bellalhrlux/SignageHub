package com.neoscoder.signora.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.neoscoder.signora.core.database.converter.Converters
import com.neoscoder.signora.core.database.dao.AppConfigDao
import com.neoscoder.signora.core.database.dao.ContentDao
import com.neoscoder.signora.core.database.dao.DeviceDao
import com.neoscoder.signora.core.database.dao.MediaFileDao
import com.neoscoder.signora.core.database.dao.PlaylistDao
import com.neoscoder.signora.core.database.dao.ScheduleDao
import com.neoscoder.signora.core.database.dao.SyncJobDao
import com.neoscoder.signora.core.database.entity.AppConfigEntity
import com.neoscoder.signora.core.database.entity.ContentEntity
import com.neoscoder.signora.core.database.entity.DeviceEntity
import com.neoscoder.signora.core.database.entity.MediaFileEntity
import com.neoscoder.signora.core.database.entity.PlaylistEntity
import com.neoscoder.signora.core.database.entity.PlaylistItemEntity
import com.neoscoder.signora.core.database.entity.ScheduleEntity
import com.neoscoder.signora.core.database.entity.SyncJobEntity

/**
 * Local source of truth for the signage player. No destructive-migration
 * fallback is configured — schema changes get real Room migrations.
 */
@Database(
    entities = [
        DeviceEntity::class,
        ContentEntity::class,
        MediaFileEntity::class,
        PlaylistEntity::class,
        PlaylistItemEntity::class,
        ScheduleEntity::class,
        SyncJobEntity::class,
        AppConfigEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun deviceDao(): DeviceDao
    abstract fun contentDao(): ContentDao
    abstract fun mediaFileDao(): MediaFileDao
    abstract fun playlistDao(): PlaylistDao
    abstract fun scheduleDao(): ScheduleDao
    abstract fun syncJobDao(): SyncJobDao
    abstract fun appConfigDao(): AppConfigDao
}
