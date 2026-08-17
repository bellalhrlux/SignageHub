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
public final class FakeContentRemoteDataSource_Factory implements Factory<FakeContentRemoteDataSource> {
  private final Provider<FakeBackendData> backendProvider;

  private FakeContentRemoteDataSource_Factory(Provider<FakeBackendData> backendProvider) {
    this.backendProvider = backendProvider;
  }

  @Override
  public FakeContentRemoteDataSource get() {
    return newInstance(backendProvider.get());
  }

  public static FakeContentRemoteDataSource_Factory create(
      Provider<FakeBackendData> backendProvider) {
    return new FakeContentRemoteDataSource_Factory(backendProvider);
  }

  public static FakeContentRemoteDataSource newInstance(FakeBackendData backend) {
    return new FakeContentRemoteDataSource(backend);
  }
}
