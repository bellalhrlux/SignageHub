package com.neoscoder.signora.feature.diagnostics;

import com.neoscoder.signora.core.device.DeviceHealthManager;
import com.neoscoder.signora.core.media.SignagePlayerManager;
import com.neoscoder.signora.core.model.repository.DeviceRepository;
import com.neoscoder.signora.core.model.repository.PlaylistRepository;
import com.neoscoder.signora.core.model.repository.SyncRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class DiagnosticsViewModel_Factory implements Factory<DiagnosticsViewModel> {
  private final Provider<DeviceRepository> deviceRepositoryProvider;

  private final Provider<SyncRepository> syncRepositoryProvider;

  private final Provider<PlaylistRepository> playlistRepositoryProvider;

  private final Provider<SignagePlayerManager> signagePlayerManagerProvider;

  private final Provider<DeviceHealthManager> deviceHealthManagerProvider;

  private DiagnosticsViewModel_Factory(Provider<DeviceRepository> deviceRepositoryProvider,
      Provider<SyncRepository> syncRepositoryProvider,
      Provider<PlaylistRepository> playlistRepositoryProvider,
      Provider<SignagePlayerManager> signagePlayerManagerProvider,
      Provider<DeviceHealthManager> deviceHealthManagerProvider) {
    this.deviceRepositoryProvider = deviceRepositoryProvider;
    this.syncRepositoryProvider = syncRepositoryProvider;
    this.playlistRepositoryProvider = playlistRepositoryProvider;
    this.signagePlayerManagerProvider = signagePlayerManagerProvider;
    this.deviceHealthManagerProvider = deviceHealthManagerProvider;
  }

  @Override
  public DiagnosticsViewModel get() {
    return newInstance(deviceRepositoryProvider.get(), syncRepositoryProvider.get(), playlistRepositoryProvider.get(), signagePlayerManagerProvider.get(), deviceHealthManagerProvider.get());
  }

  public static DiagnosticsViewModel_Factory create(
      Provider<DeviceRepository> deviceRepositoryProvider,
      Provider<SyncRepository> syncRepositoryProvider,
      Provider<PlaylistRepository> playlistRepositoryProvider,
      Provider<SignagePlayerManager> signagePlayerManagerProvider,
      Provider<DeviceHealthManager> deviceHealthManagerProvider) {
    return new DiagnosticsViewModel_Factory(deviceRepositoryProvider, syncRepositoryProvider, playlistRepositoryProvider, signagePlayerManagerProvider, deviceHealthManagerProvider);
  }

  public static DiagnosticsViewModel newInstance(DeviceRepository deviceRepository,
      SyncRepository syncRepository, PlaylistRepository playlistRepository,
      SignagePlayerManager signagePlayerManager, DeviceHealthManager deviceHealthManager) {
    return new DiagnosticsViewModel(deviceRepository, syncRepository, playlistRepository, signagePlayerManager, deviceHealthManager);
  }
}
