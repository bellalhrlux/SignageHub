package com.neoscoder.signora.core.database

import android.content.Context
import androidx.room.Room
import com.neoscoder.signora.core.database.dao.AppConfigDao
import com.neoscoder.signora.core.database.dao.ContentDao
import com.neoscoder.signora.core.database.dao.DeviceDao
import com.neoscoder.signora.core.database.dao.MediaFileDao
import com.neoscoder.signora.core.database.dao.PlaylistDao
import com.neoscoder.signora.core.database.dao.ScheduleDao
import com.neoscoder.signora.core.database.dao.SyncJobDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private const val DATABASE_NAME = "signora.db"

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, DATABASE_NAME).build()

    @Provides
    fun provideDeviceDao(database: AppDatabase): DeviceDao = database.deviceDao()

    @Provides
    fun provideContentDao(database: AppDatabase): ContentDao = database.contentDao()

    @Provides
    fun provideMediaFileDao(database: AppDatabase): MediaFileDao = database.mediaFileDao()

    @Provides
    fun providePlaylistDao(database: AppDatabase): PlaylistDao = database.playlistDao()

    @Provides
    fun provideScheduleDao(database: AppDatabase): ScheduleDao = database.scheduleDao()

    @Provides
    fun provideSyncJobDao(database: AppDatabase): SyncJobDao = database.syncJobDao()

    @Provides
    fun provideAppConfigDao(database: AppDatabase): AppConfigDao = database.appConfigDao()
}
