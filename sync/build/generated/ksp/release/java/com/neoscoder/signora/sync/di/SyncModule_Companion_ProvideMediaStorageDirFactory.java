package com.neoscoder.signora.sync.di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.io.File;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata({
    "com.neoscoder.signora.sync.MediaStorageDir",
    "dagger.hilt.android.qualifiers.ApplicationContext"
})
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
public final class SyncModule_Companion_ProvideMediaStorageDirFactory implements Factory<File> {
  private final Provider<Context> contextProvider;

  private SyncModule_Companion_ProvideMediaStorageDirFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public File get() {
    return provideMediaStorageDir(contextProvider.get());
  }

  public static SyncModule_Companion_ProvideMediaStorageDirFactory create(
      Provider<Context> contextProvider) {
    return new SyncModule_Companion_ProvideMediaStorageDirFactory(contextProvider);
  }

  public static File provideMediaStorageDir(Context context) {
    return Preconditions.checkNotNullFromProvides(SyncModule.Companion.provideMediaStorageDir(context));
  }
}
