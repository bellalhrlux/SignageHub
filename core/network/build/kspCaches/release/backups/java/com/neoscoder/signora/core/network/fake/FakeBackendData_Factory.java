package com.neoscoder.signora.core.network.fake;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class FakeBackendData_Factory implements Factory<FakeBackendData> {
  @Override
  public FakeBackendData get() {
    return newInstance();
  }

  public static FakeBackendData_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FakeBackendData newInstance() {
    return new FakeBackendData();
  }

  private static final class InstanceHolder {
    static final FakeBackendData_Factory INSTANCE = new FakeBackendData_Factory();
  }
}
