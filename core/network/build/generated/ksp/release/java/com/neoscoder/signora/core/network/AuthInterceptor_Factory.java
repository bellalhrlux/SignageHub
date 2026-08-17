package com.neoscoder.signora.core.network;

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
public final class AuthInterceptor_Factory implements Factory<AuthInterceptor> {
  private final Provider<DeviceIdentityStore> deviceIdentityStoreProvider;

  private AuthInterceptor_Factory(Provider<DeviceIdentityStore> deviceIdentityStoreProvider) {
    this.deviceIdentityStoreProvider = deviceIdentityStoreProvider;
  }

  @Override
  public AuthInterceptor get() {
    return newInstance(deviceIdentityStoreProvider.get());
  }

  public static AuthInterceptor_Factory create(
      Provider<DeviceIdentityStore> deviceIdentityStoreProvider) {
    return new AuthInterceptor_Factory(deviceIdentityStoreProvider);
  }

  public static AuthInterceptor newInstance(DeviceIdentityStore deviceIdentityStore) {
    return new AuthInterceptor(deviceIdentityStore);
  }
}
