package com.neoscoder.signora.sync;

import com.neoscoder.signora.core.device.AppRestartManager;
import com.neoscoder.signora.core.device.KioskManager;
import com.neoscoder.signora.core.logging.AppLogger;
import com.neoscoder.signora.core.model.repository.ContentRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.io.File;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata("com.neoscoder.signora.sync.MediaStorageDir")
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
public final class DefaultDeviceCommandHandler_Factory implements Factory<DefaultDeviceCommandHandler> {
  private final Provider<SyncScheduler> syncSchedulerProvider;

  private final Provider<AppRestartManager> appRestartManagerProvider;

  private final Provider<KioskManager> kioskManagerProvider;

  private final Provider<ContentRepository> contentRepositoryProvider;

  private final Provider<File> storageDirProvider;

  private final Provider<AppLogger> appLoggerProvider;

  private DefaultDeviceCommandHandler_Factory(Provider<SyncScheduler> syncSchedulerProvider,
      Provider<AppRestartManager> appRestartManagerProvider,
      Provider<KioskManager> kioskManagerProvider,
      Provider<ContentRepository> contentRepositoryProvider, Provider<File> storageDirProvider,
      Provider<AppLogger> appLoggerProvider) {
    this.syncSchedulerProvider = syncSchedulerProvider;
    this.appRestartManagerProvider = appRestartManagerProvider;
    this.kioskManagerProvider = kioskManagerProvider;
    this.contentRepositoryProvider = contentRepositoryProvider;
    this.storageDirProvider = storageDirProvider;
    this.appLoggerProvider = appLoggerProvider;
  }

  @Override
  public DefaultDeviceCommandHandler get() {
    return newInstance(syncSchedulerProvider.get(), appRestartManagerProvider.get(), kioskManagerProvider.get(), contentRepositoryProvider.get(), storageDirProvider.get(), appLoggerProvider.get());
  }

  public static DefaultDeviceCommandHandler_Factory create(
      Provider<SyncScheduler> syncSchedulerProvider,
      Provider<AppRestartManager> appRestartManagerProvider,
      Provider<KioskManager> kioskManagerProvider,
      Provider<ContentRepository> contentRepositoryProvider, Provider<File> storageDirProvider,
      Provider<AppLogger> appLoggerProvider) {
    return new DefaultDeviceCommandHandler_Factory(syncSchedulerProvider, appRestartManagerProvider, kioskManagerProvider, contentRepositoryProvider, storageDirProvider, appLoggerProvider);
  }

  public static DefaultDeviceCommandHandler newInstance(SyncScheduler syncScheduler,
      AppRestartManager appRestartManager, KioskManager kioskManager,
      ContentRepository contentRepository, File storageDir, AppLogger appLogger) {
    return new DefaultDeviceCommandHandler(syncScheduler, appRestartManager, kioskManager, contentRepository, storageDir, appLogger);
  }
}
