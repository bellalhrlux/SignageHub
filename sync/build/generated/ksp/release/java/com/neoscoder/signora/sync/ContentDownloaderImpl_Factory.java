package com.neoscoder.signora.sync;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.io.File;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata("com.neoscoder.signora.sync.MediaStorageDir")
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
public final class ContentDownloaderImpl_Factory implements Factory<ContentDownloaderImpl> {
  private final Provider<ContentSource> contentSourceProvider;

  private final Provider<File> storageDirProvider;

  private ContentDownloaderImpl_Factory(Provider<ContentSource> contentSourceProvider,
      Provider<File> storageDirProvider) {
    this.contentSourceProvider = contentSourceProvider;
    this.storageDirProvider = storageDirProvider;
  }

  @Override
  public ContentDownloaderImpl get() {
    return newInstance(contentSourceProvider.get(), storageDirProvider.get());
  }

  public static ContentDownloaderImpl_Factory create(Provider<ContentSource> contentSourceProvider,
      Provider<File> storageDirProvider) {
    return new ContentDownloaderImpl_Factory(contentSourceProvider, storageDirProvider);
  }

  public static ContentDownloaderImpl newInstance(ContentSource contentSource, File storageDir) {
    return new ContentDownloaderImpl(contentSource, storageDir);
  }
}
