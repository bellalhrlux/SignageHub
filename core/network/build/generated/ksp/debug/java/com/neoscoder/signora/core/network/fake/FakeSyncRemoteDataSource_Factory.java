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
public final class FakeSyncRemoteDataSource_Factory implements Factory<FakeSyncRemoteDataSource> {
  private final Provider<FakeBackendData> backendProvider;

  private FakeSyncRemoteDataSource_Factory(Provider<FakeBackendData> backendProvider) {
    this.backendProvider = backendProvider;
  }

  @Override
  public FakeSyncRemoteDataSource get() {
    return newInstance(backendProvider.get());
  }

  public static FakeSyncRemoteDataSource_Factory create(Provider<FakeBackendData> backendProvider) {
    return new FakeSyncRemoteDataSource_Factory(backendProvider);
  }

  public static FakeSyncRemoteDataSource newInstance(FakeBackendData backend) {
    return new FakeSyncRemoteDataSource(backend);
  }
}
