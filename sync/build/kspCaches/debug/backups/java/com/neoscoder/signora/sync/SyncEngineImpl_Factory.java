package com.neoscoder.signora.sync;

import com.neoscoder.signora.core.logging.AppLogger;
import com.neoscoder.signora.core.model.repository.ContentRepository;
import com.neoscoder.signora.core.model.repository.PlaylistRepository;
import com.neoscoder.signora.core.model.repository.ScheduleRepository;
import com.neoscoder.signora.core.model.repository.SyncRepository;
import com.neoscoder.signora.core.network.remote.ContentRemoteDataSource;
import com.neoscoder.signora.core.network.remote.PlaylistRemoteDataSource;
import com.neoscoder.signora.core.network.remote.ScheduleRemoteDataSource;
import com.neoscoder.signora.core.network.remote.SyncRemoteDataSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class SyncEngineImpl_Factory implements Factory<SyncEngineImpl> {
  private final Provider<SyncRemoteDataSource> syncRemoteDataSourceProvider;

  private final Provider<ContentRemoteDataSource> contentRemoteDataSourceProvider;

  private final Provider<PlaylistRemoteDataSource> playlistRemoteDataSourceProvider;

  private final Provider<ScheduleRemoteDataSource> scheduleRemoteDataSourceProvider;

  private final Provider<ContentRepository> contentRepositoryProvider;

  private final Provider<PlaylistRepository> playlistRepositoryProvider;

  private final Provider<ScheduleRepository> scheduleRepositoryProvider;

  private final Provider<SyncRepository> syncRepositoryProvider;

  private final Provider<ContentDownloader> contentDownloaderProvider;

  private final Provider<AppLogger> appLoggerProvider;

  private SyncEngineImpl_Factory(Provider<SyncRemoteDataSource> syncRemoteDataSourceProvider,
      Provider<ContentRemoteDataSource> contentRemoteDataSourceProvider,
      Provider<PlaylistRemoteDataSource> playlistRemoteDataSourceProvider,
      Provider<ScheduleRemoteDataSource> scheduleRemoteDataSourceProvider,
      Provider<ContentRepository> contentRepositoryProvider,
      Provider<PlaylistRepository> playlistRepositoryProvider,
      Provider<ScheduleRepository> scheduleRepositoryProvider,
      Provider<SyncRepository> syncRepositoryProvider,
      Provider<ContentDownloader> contentDownloaderProvider,
      Provider<AppLogger> appLoggerProvider) {
    this.syncRemoteDataSourceProvider = syncRemoteDataSourceProvider;
    this.contentRemoteDataSourceProvider = contentRemoteDataSourceProvider;
    this.playlistRemoteDataSourceProvider = playlistRemoteDataSourceProvider;
    this.scheduleRemoteDataSourceProvider = scheduleRemoteDataSourceProvider;
    this.contentRepositoryProvider = contentRepositoryProvider;
    this.playlistRepositoryProvider = playlistRepositoryProvider;
    this.scheduleRepositoryProvider = scheduleRepositoryProvider;
    this.syncRepositoryProvider = syncRepositoryProvider;
    this.contentDownloaderProvider = contentDownloaderProvider;
    this.appLoggerProvider = appLoggerProvider;
  }

  @Override
  public SyncEngineImpl get() {
    return newInstance(syncRemoteDataSourceProvider.get(), contentRemoteDataSourceProvider.get(), playlistRemoteDataSourceProvider.get(), scheduleRemoteDataSourceProvider.get(), contentRepositoryProvider.get(), playlistRepositoryProvider.get(), scheduleRepositoryProvider.get(), syncRepositoryProvider.get(), contentDownloaderProvider.get(), appLoggerProvider.get());
  }

  public static SyncEngineImpl_Factory create(
      Provider<SyncRemoteDataSource> syncRemoteDataSourceProvider,
      Provider<ContentRemoteDataSource> contentRemoteDataSourceProvider,
      Provider<PlaylistRemoteDataSource> playlistRemoteDataSourceProvider,
      Provider<ScheduleRemoteDataSource> scheduleRemoteDataSourceProvider,
      Provider<ContentRepository> contentRepositoryProvider,
      Provider<PlaylistRepository> playlistRepositoryProvider,
      Provider<ScheduleRepository> scheduleRepositoryProvider,
      Provider<SyncRepository> syncRepositoryProvider,
      Provider<ContentDownloader> contentDownloaderProvider,
      Provider<AppLogger> appLoggerProvider) {
    return new SyncEngineImpl_Factory(syncRemoteDataSourceProvider, contentRemoteDataSourceProvider, playlistRemoteDataSourceProvider, scheduleRemoteDataSourceProvider, contentRepositoryProvider, playlistRepositoryProvider, scheduleRepositoryProvider, syncRepositoryProvider, contentDownloaderProvider, appLoggerProvider);
  }

  public static SyncEngineImpl newInstance(SyncRemoteDataSource syncRemoteDataSource,
      ContentRemoteDataSource contentRemoteDataSource,
      PlaylistRemoteDataSource playlistRemoteDataSource,
      ScheduleRemoteDataSource scheduleRemoteDataSource, ContentRepository contentRepository,
      PlaylistRepository playlistRepository, ScheduleRepository scheduleRepository,
      SyncRepository syncRepository, ContentDownloader contentDownloader, AppLogger appLogger) {
    return new SyncEngineImpl(syncRemoteDataSource, contentRemoteDataSource, playlistRemoteDataSource, scheduleRemoteDataSource, contentRepository, playlistRepository, scheduleRepository, syncRepository, contentDownloader, appLogger);
  }
}
