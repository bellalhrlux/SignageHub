package com.neoscoder.signora.core.data.repository;

import com.neoscoder.signora.core.database.dao.SyncJobDao;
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
public final class SyncRepositoryImpl_Factory implements Factory<SyncRepositoryImpl> {
  private final Provider<SyncJobDao> syncJobDaoProvider;

  private SyncRepositoryImpl_Factory(Provider<SyncJobDao> syncJobDaoProvider) {
    this.syncJobDaoProvider = syncJobDaoProvider;
  }

  @Override
  public SyncRepositoryImpl get() {
    return newInstance(syncJobDaoProvider.get());
  }

  public static SyncRepositoryImpl_Factory create(Provider<SyncJobDao> syncJobDaoProvider) {
    return new SyncRepositoryImpl_Factory(syncJobDaoProvider);
  }

  public static SyncRepositoryImpl newInstance(SyncJobDao syncJobDao) {
    return new SyncRepositoryImpl(syncJobDao);
  }
}
