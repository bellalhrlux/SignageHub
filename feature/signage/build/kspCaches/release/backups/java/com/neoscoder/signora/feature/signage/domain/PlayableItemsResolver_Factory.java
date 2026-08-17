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
public final class PlayableItemsResolver_Factory implements Factory<PlayableItemsResolver> {
  @Override
  public PlayableItemsResolver get() {
    return newInstance();
  }

  public static PlayableItemsResolver_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static PlayableItemsResolver newInstance() {
    return new PlayableItemsResolver();
  }

  private static final class InstanceHolder {
    static final PlayableItemsResolver_Factory INSTANCE = new PlayableItemsResolver_Factory();
  }
}
