package com.neoscoder.signora.core.media;

import androidx.media3.exoplayer.ExoPlayer;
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
public final class SignagePlayerManagerImpl_Factory implements Factory<SignagePlayerManagerImpl> {
  private final Provider<ExoPlayer> exoPlayerProvider;

  private SignagePlayerManagerImpl_Factory(Provider<ExoPlayer> exoPlayerProvider) {
    this.exoPlayerProvider = exoPlayerProvider;
  }

  @Override
  public SignagePlayerManagerImpl get() {
    return newInstance(exoPlayerProvider.get());
  }

  public static SignagePlayerManagerImpl_Factory create(Provider<ExoPlayer> exoPlayerProvider) {
    return new SignagePlayerManagerImpl_Factory(exoPlayerProvider);
  }

  public static SignagePlayerManagerImpl newInstance(ExoPlayer exoPlayer) {
    return new SignagePlayerManagerImpl(exoPlayer);
  }
}
