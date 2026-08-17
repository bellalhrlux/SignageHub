package com.neoscoder.signora.sync.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.neoscoder.signora.core.device.DeviceHealthManager;
import com.neoscoder.signora.core.logging.AppLogger;
import com.neoscoder.signora.core.media.SignagePlayerManager;
import com.neoscoder.signora.core.model.DeviceCommandHandler;
import com.neoscoder.signora.core.model.repository.DeviceRepository;
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class HeartbeatWorker_Factory {
  private final Provider<DeviceRepository> deviceRepositoryProvider;

  private final Provider<DeviceRemoteDataSource> deviceRemoteDataSourceProvider;

  private final Provider<DeviceHealthManager> deviceHealthManagerProvider;

  private final Provider<SignagePlayerManager> signagePlayerManagerProvider;

  private final Provider<DeviceCommandHandler> deviceCommandHandlerProvider;

  private final Provider<AppLogger> appLoggerProvider;

  private HeartbeatWorker_Factory(Provider<DeviceRepository> deviceRepositoryProvider,
      Provider<DeviceRemoteDataSource> deviceRemoteDataSourceProvider,
      Provider<DeviceHealthManager> deviceHealthManagerProvider,
      Provider<SignagePlayerManager> signagePlayerManagerProvider,
      Provider<DeviceCommandHandler> deviceCommandHandlerProvider,
      Provider<AppLogger> appLoggerProvider) {
    this.deviceRepositoryProvider = deviceRepositoryProvider;
    this.deviceRemoteDataSourceProvider = deviceRemoteDataSourceProvider;
    this.deviceHealthManagerProvider = deviceHealthManagerProvider;
    this.signagePlayerManagerProvider = signagePlayerManagerProvider;
    this.deviceCommandHandlerProvider = deviceCommandHandlerProvider;
    this.appLoggerProvider = appLoggerProvider;
  }

  public HeartbeatWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, deviceRepositoryProvider.get(), deviceRemoteDataSourceProvider.get(), deviceHealthManagerProvider.get(), signagePlayerManagerProvider.get(), deviceCommandHandlerProvider.get(), appLoggerProvider.get());
  }

  public static HeartbeatWorker_Factory create(Provider<DeviceRepository> deviceRepositoryProvider,
      Provider<DeviceRemoteDataSource> deviceRemoteDataSourceProvider,
      Provider<DeviceHealthManager> deviceHealthManagerProvider,
      Provider<SignagePlayerManager> signagePlayerManagerProvider,
      Provider<DeviceCommandHandler> deviceCommandHandlerProvider,
      Provider<AppLogger> appLoggerProvider) {
    return new HeartbeatWorker_Factory(deviceRepositoryProvider, deviceRemoteDataSourceProvider, deviceHealthManagerProvider, signagePlayerManagerProvider, deviceCommandHandlerProvider, appLoggerProvider);
  }

  public static HeartbeatWorker newInstance(Context context, WorkerParameters params,
      DeviceRepository deviceRepository, DeviceRemoteDataSource deviceRemoteDataSource,
      DeviceHealthManager deviceHealthManager, SignagePlayerManager signagePlayerManager,
      DeviceCommandHandler deviceCommandHandler, AppLogger appLogger) {
    return new HeartbeatWorker(context, params, deviceRepository, deviceRemoteDataSource, deviceHealthManager, signagePlayerManager, deviceCommandHandler, appLogger);
  }
}
