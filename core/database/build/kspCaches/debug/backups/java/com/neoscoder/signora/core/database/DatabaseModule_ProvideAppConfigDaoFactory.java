package com.neoscoder.signora.core.database;

import com.neoscoder.signora.core.database.dao.AppConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideAppConfigDaoFactory implements Factory<AppConfigDao> {
  private final Provider<AppDatabase> databaseProvider;

  private DatabaseModule_ProvideAppConfigDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AppConfigDao get() {
    return provideAppConfigDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideAppConfigDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideAppConfigDaoFactory(databaseProvider);
  }

  public static AppConfigDao provideAppConfigDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAppConfigDao(database));
  }
}
