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
public final class FakePlaylistRemoteDataSource_Factory implements Factory<FakePlaylistRemoteDataSource> {
  private final Provider<FakeBackendData> backendProvider;

  private FakePlaylistRemoteDataSource_Factory(Provider<FakeBackendData> backendProvider) {
    this.backendProvider = backendProvider;
  }

  @Override
  public FakePlaylistRemoteDataSource get() {
    return newInstance(backendProvider.get());
  }

  public static FakePlaylistRemoteDataSource_Factory create(
      Provider<FakeBackendData> backendProvider) {
    return new FakePlaylistRemoteDataSource_Factory(backendProvider);
  }

  public static FakePlaylistRemoteDataSource newInstance(FakeBackendData backend) {
    return new FakePlaylistRemoteDataSource(backend);
  }
}
