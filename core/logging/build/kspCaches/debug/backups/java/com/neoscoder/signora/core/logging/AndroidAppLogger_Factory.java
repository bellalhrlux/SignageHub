package com.neoscoder.signora.core.logging;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class AndroidAppLogger_Factory implements Factory<AndroidAppLogger> {
  @Override
  public AndroidAppLogger get() {
    return newInstance();
  }

  public static AndroidAppLogger_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AndroidAppLogger newInstance() {
    return new AndroidAppLogger();
  }

  private static final class InstanceHolder {
    static final AndroidAppLogger_Factory INSTANCE = new AndroidAppLogger_Factory();
  }
}
