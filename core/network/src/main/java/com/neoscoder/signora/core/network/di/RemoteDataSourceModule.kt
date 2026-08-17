package com.neoscoder.signora.core.network.di

import com.neoscoder.signora.core.network.fake.FakeContentRemoteDataSource
import com.neoscoder.signora.core.network.fake.FakeDeviceRemoteDataSource
import com.neoscoder.signora.core.network.fake.FakePlaylistRemoteDataSource
import com.neoscoder.signora.core.network.fake.FakeScheduleRemoteDataSource
import com.neoscoder.signora.core.network.fake.FakeSyncRemoteDataSource
import com.neoscoder.signora.core.network.remote.ContentRemoteDataSource
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource
import com.neoscoder.signora.core.network.remote.PlaylistRemoteDataSource
import com.neoscoder.signora.core.network.remote.ScheduleRemoteDataSource
import com.neoscoder.signora.core.network.remote.SyncRemoteDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * THE swap point for a real backend: when one exists, replace each binding's
 * right-hand side with a RealXRemoteDataSource (built on the Retrofit/OkHttp
 * plumbing already wired in NetworkModule) — nothing above core:network
 * (repositories, sync engine, ViewModels, UI) needs to change.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RemoteDataSourceModule {
    @Binds
    @Singleton
    abstract fun bindDeviceRemoteDataSource(impl: FakeDeviceRemoteDataSource): DeviceRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindContentRemoteDataSource(impl: FakeContentRemoteDataSource): ContentRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindPlaylistRemoteDataSource(impl: FakePlaylistRemoteDataSource): PlaylistRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindScheduleRemoteDataSource(impl: FakeScheduleRemoteDataSource): ScheduleRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindSyncRemoteDataSource(impl: FakeSyncRemoteDataSource): SyncRemoteDataSource
}
