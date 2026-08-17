package com.neoscoder.signora.core.network.fake;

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
public final class FakeDeviceRemoteDataSource_Factory implements Factory<FakeDeviceRemoteDataSource> {
  private final Provider<FakeBackendData> backendProvider;

  private FakeDeviceRemoteDataSource_Factory(Provider<FakeBackendData> backendProvider) {
    this.backendProvider = backendProvider;
  }

  @Override
  public FakeDeviceRemoteDataSource get() {
    return newInstance(backendProvider.get());
  }

  public static FakeDeviceRemoteDataSource_Factory create(
      Provider<FakeBackendData> backendProvider) {
    return new FakeDeviceRemoteDataSource_Factory(backendProvider);
  }

  public static FakeDeviceRemoteDataSource newInstance(FakeBackendData backend) {
    return new FakeDeviceRemoteDataSource(backend);
  }
}
