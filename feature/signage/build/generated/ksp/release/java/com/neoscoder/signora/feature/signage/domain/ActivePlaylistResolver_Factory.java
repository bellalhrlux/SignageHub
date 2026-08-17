package com.neoscoder.signora.feature.signage.domain;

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
public final class ActivePlaylistResolver_Factory implements Factory<ActivePlaylistResolver> {
  @Override
  public ActivePlaylistResolver get() {
    return newInstance();
  }

  public static ActivePlaylistResolver_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ActivePlaylistResolver newInstance() {
    return new ActivePlaylistResolver();
  }

  private static final class InstanceHolder {
    static final ActivePlaylistResolver_Factory INSTANCE = new ActivePlaylistResolver_Factory();
  }
}
