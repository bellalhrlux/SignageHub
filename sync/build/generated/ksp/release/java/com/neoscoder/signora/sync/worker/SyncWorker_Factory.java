package com.neoscoder.signora.sync.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.neoscoder.signora.core.logging.AppLogger;
import com.neoscoder.signora.sync.SyncEngine;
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
public final class SyncWorker_Factory {
  private final Provider<SyncEngine> syncEngineProvider;

  private final Provider<AppLogger> appLoggerProvider;

  private SyncWorker_Factory(Provider<SyncEngine> syncEngineProvider,
      Provider<AppLogger> appLoggerProvider) {
    this.syncEngineProvider = syncEngineProvider;
    this.appLoggerProvider = appLoggerProvider;
  }

  public SyncWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, syncEngineProvider.get(), appLoggerProvider.get());
  }

  public static SyncWorker_Factory create(Provider<SyncEngine> syncEngineProvider,
      Provider<AppLogger> appLoggerProvider) {
    return new SyncWorker_Factory(syncEngineProvider, appLoggerProvider);
  }

  public static SyncWorker newInstance(Context context, WorkerParameters params,
      SyncEngine syncEngine, AppLogger appLogger) {
    return new SyncWorker(context, params, syncEngine, appLogger);
  }
}
