package com.neoscoder.signora.sync.di

import android.content.Context
import com.neoscoder.signora.core.model.DeviceCommandHandler
import com.neoscoder.signora.sync.AndroidContentSource
import com.neoscoder.signora.sync.ContentDownloader
import com.neoscoder.signora.sync.ContentDownloaderImpl
import com.neoscoder.signora.sync.ContentSource
import com.neoscoder.signora.sync.DefaultDeviceCommandHandler
import com.neoscoder.signora.sync.MediaStorageDir
import com.neoscoder.signora.sync.SyncEngine
import com.neoscoder.signora.sync.SyncEngineImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import java.io.File
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SyncModule {
    @Binds
    @Singleton
    abstract fun bindContentSource(impl: AndroidContentSource): ContentSource

    @Binds
    @Singleton
    abstract fun bindContentDownloader(impl: ContentDownloaderImpl): ContentDownloader

    @Binds
    @Singleton
    abstract fun bindSyncEngine(impl: SyncEngineImpl): SyncEngine

    @Binds
    @Singleton
    abstract fun bindDeviceCommandHandler(impl: DefaultDeviceCommandHandler): DeviceCommandHandler

    companion object {
        @Provides
        @MediaStorageDir
        fun provideMediaStorageDir(@ApplicationContext context: Context): File =
            File(context.filesDir, "media")
    }
}
