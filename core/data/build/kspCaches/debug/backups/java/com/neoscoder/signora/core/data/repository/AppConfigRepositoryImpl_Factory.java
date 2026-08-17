package com.neoscoder.signora.core.data.repository;

import com.neoscoder.signora.core.database.dao.AppConfigDao;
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
public final class AppConfigRepositoryImpl_Factory implements Factory<AppConfigRepositoryImpl> {
  private final Provider<AppConfigDao> appConfigDaoProvider;

  private AppConfigRepositoryImpl_Factory(Provider<AppConfigDao> appConfigDaoProvider) {
    this.appConfigDaoProvider = appConfigDaoProvider;
  }

  @Override
  public AppConfigRepositoryImpl get() {
    return newInstance(appConfigDaoProvider.get());
  }

  public static AppConfigRepositoryImpl_Factory create(
      Provider<AppConfigDao> appConfigDaoProvider) {
    return new AppConfigRepositoryImpl_Factory(appConfigDaoProvider);
  }

  public static AppConfigRepositoryImpl newInstance(AppConfigDao appConfigDao) {
    return new AppConfigRepositoryImpl(appConfigDao);
  }
}
