package com.neoscoder.signora.core.media;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class MediaModule_Companion_ProvideExoPlayerFactory implements Factory<ExoPlayer> {
  private final Provider<Context> contextProvider;

  private MediaModule_Companion_ProvideExoPlayerFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ExoPlayer get() {
    return provideExoPlayer(contextProvider.get());
  }

  public static MediaModule_Companion_ProvideExoPlayerFactory create(
      Provider<Context> contextProvider) {
    return new MediaModule_Companion_ProvideExoPlayerFactory(contextProvider);
  }

  public static ExoPlayer provideExoPlayer(Context context) {
    return Preconditions.checkNotNullFromProvides(MediaModule.Companion.provideExoPlayer(context));
  }
}
