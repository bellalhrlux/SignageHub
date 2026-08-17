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
public final class FakeScheduleRemoteDataSource_Factory implements Factory<FakeScheduleRemoteDataSource> {
  private final Provider<FakeBackendData> backendProvider;

  private FakeScheduleRemoteDataSource_Factory(Provider<FakeBackendData> backendProvider) {
    this.backendProvider = backendProvider;
  }

  @Override
  public FakeScheduleRemoteDataSource get() {
    return newInstance(backendProvider.get());
  }

  public static FakeScheduleRemoteDataSource_Factory create(
      Provider<FakeBackendData> backendProvider) {
    return new FakeScheduleRemoteDataSource_Factory(backendProvider);
  }

  public static FakeScheduleRemoteDataSource newInstance(FakeBackendData backend) {
    return new FakeScheduleRemoteDataSource(backend);
  }
}
