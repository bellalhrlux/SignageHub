package com.neoscoder.signora.feature.onboarding.domain;

import com.neoscoder.signora.core.device.DeviceInfoProvider;
import com.neoscoder.signora.core.model.repository.DeviceRepository;
import com.neoscoder.signora.core.network.remote.DeviceRemoteDataSource;
import com.neoscoder.signora.core.security.DeviceIdentityStore;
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
public final class RegisterDeviceUseCase_Factory implements Factory<RegisterDeviceUseCase> {
  private final Provider<DeviceRemoteDataSource> deviceRemoteDataSourceProvider;

  private final Provider<DeviceRepository> deviceRepositoryProvider;

  private final Provider<DeviceIdentityStore> deviceIdentityStoreProvider;

  private final Provider<DeviceInfoProvider> deviceInfoProvider;

  private RegisterDeviceUseCase_Factory(
      Provider<DeviceRemoteDataSource> deviceRemoteDataSourceProvider,
      Provider<DeviceRepository> deviceRepositoryProvider,
      Provider<DeviceIdentityStore> deviceIdentityStoreProvider,
      Provider<DeviceInfoProvider> deviceInfoProvider) {
    this.deviceRemoteDataSourceProvider = deviceRemoteDataSourceProvider;
    this.deviceRepositoryProvider = deviceRepositoryProvider;
    this.deviceIdentityStoreProvider = deviceIdentityStoreProvider;
    this.deviceInfoProvider = deviceInfoProvider;
  }

  @Override
  public RegisterDeviceUseCase get() {
    return newInstance(deviceRemoteDataSourceProvider.get(), deviceRepositoryProvider.get(), deviceIdentityStoreProvider.get(), deviceInfoProvider.get());
  }

  public static RegisterDeviceUseCase_Factory create(
      Provider<DeviceRemoteDataSource> deviceRemoteDataSourceProvider,
      Provider<DeviceRepository> deviceRepositoryProvider,
      Provider<DeviceIdentityStore> deviceIdentityStoreProvider,
      Provider<DeviceInfoProvider> deviceInfoProvider) {
    return new RegisterDeviceUseCase_Factory(deviceRemoteDataSourceProvider, deviceRepositoryProvider, deviceIdentityStoreProvider, deviceInfoProvider);
  }

  public static RegisterDeviceUseCase newInstance(DeviceRemoteDataSource deviceRemoteDataSource,
      DeviceRepository deviceRepository, DeviceIdentityStore deviceIdentityStore,
      DeviceInfoProvider deviceInfoProvider) {
    return new RegisterDeviceUseCase(deviceRemoteDataSource, deviceRepository, deviceIdentityStore, deviceInfoProvider);
  }
}
