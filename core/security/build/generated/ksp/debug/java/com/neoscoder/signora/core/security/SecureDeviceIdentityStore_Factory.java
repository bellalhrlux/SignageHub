package com.neoscoder.signora.core.security;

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
public final class SecureDeviceIdentityStore_Factory implements Factory<SecureDeviceIdentityStore> {
  private final Provider<SecureStorage> secureStorageProvider;

  private SecureDeviceIdentityStore_Factory(Provider<SecureStorage> secureStorageProvider) {
    this.secureStorageProvider = secureStorageProvider;
  }

  @Override
  public SecureDeviceIdentityStore get() {
    return newInstance(secureStorageProvider.get());
  }

  public static SecureDeviceIdentityStore_Factory create(
      Provider<SecureStorage> secureStorageProvider) {
    return new SecureDeviceIdentityStore_Factory(secureStorageProvider);
  }

  public static SecureDeviceIdentityStore newInstance(SecureStorage secureStorage) {
    return new SecureDeviceIdentityStore(secureStorage);
  }
}
