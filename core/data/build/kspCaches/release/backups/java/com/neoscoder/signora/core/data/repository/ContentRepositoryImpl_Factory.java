package com.neoscoder.signora.core.data.repository;

import com.neoscoder.signora.core.database.dao.ContentDao;
import com.neoscoder.signora.core.database.dao.MediaFileDao;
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
public final class ContentRepositoryImpl_Factory implements Factory<ContentRepositoryImpl> {
  private final Provider<ContentDao> contentDaoProvider;

  private final Provider<MediaFileDao> mediaFileDaoProvider;

  private ContentRepositoryImpl_Factory(Provider<ContentDao> contentDaoProvider,
      Provider<MediaFileDao> mediaFileDaoProvider) {
    this.contentDaoProvider = contentDaoProvider;
    this.mediaFileDaoProvider = mediaFileDaoProvider;
  }

  @Override
  public ContentRepositoryImpl get() {
    return newInstance(contentDaoProvider.get(), mediaFileDaoProvider.get());
  }

  public static ContentRepositoryImpl_Factory create(Provider<ContentDao> contentDaoProvider,
      Provider<MediaFileDao> mediaFileDaoProvider) {
    return new ContentRepositoryImpl_Factory(contentDaoProvider, mediaFileDaoProvider);
  }

  public static ContentRepositoryImpl newInstance(ContentDao contentDao,
      MediaFileDao mediaFileDao) {
    return new ContentRepositoryImpl(contentDao, mediaFileDao);
  }
}
