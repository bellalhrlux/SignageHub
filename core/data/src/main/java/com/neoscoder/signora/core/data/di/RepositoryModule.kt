package com.neoscoder.signora.core.data.di

import com.neoscoder.signora.core.data.repository.AppConfigRepositoryImpl
import com.neoscoder.signora.core.data.repository.ContentRepositoryImpl
import com.neoscoder.signora.core.data.repository.DeviceRepositoryImpl
import com.neoscoder.signora.core.data.repository.PlaylistRepositoryImpl
import com.neoscoder.signora.core.data.repository.ScheduleRepositoryImpl
import com.neoscoder.signora.core.data.repository.SyncRepositoryImpl
import com.neoscoder.signora.core.model.repository.AppConfigRepository
import com.neoscoder.signora.core.model.repository.ContentRepository
import com.neoscoder.signora.core.model.repository.DeviceRepository
import com.neoscoder.signora.core.model.repository.PlaylistRepository
import com.neoscoder.signora.core.model.repository.ScheduleRepository
import com.neoscoder.signora.core.model.repository.SyncRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindDeviceRepository(impl: DeviceRepositoryImpl): DeviceRepository

    @Binds
    @Singleton
    abstract fun bindContentRepository(impl: ContentRepositoryImpl): ContentRepository

    @Binds
    @Singleton
    abstract fun bindPlaylistRepository(impl: PlaylistRepositoryImpl): PlaylistRepository

    @Binds
    @Singleton
    abstract fun bindScheduleRepository(impl: ScheduleRepositoryImpl): ScheduleRepository

    @Binds
    @Singleton
    abstract fun bindAppConfigRepository(impl: AppConfigRepositoryImpl): AppConfigRepository

    @Binds
    @Singleton
    abstract fun bindSyncRepository(impl: SyncRepositoryImpl): SyncRepository
}
