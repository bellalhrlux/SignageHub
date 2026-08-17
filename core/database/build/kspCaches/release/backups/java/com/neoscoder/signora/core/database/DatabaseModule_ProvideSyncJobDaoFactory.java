package com.neoscoder.signora.core.database;

import com.neoscoder.signora.core.database.dao.SyncJobDao;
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
public final class DatabaseModule_ProvideSyncJobDaoFactory implements Factory<SyncJobDao> {
  private final Provider<AppDatabase> databaseProvider;

  private DatabaseModule_ProvideSyncJobDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public SyncJobDao get() {
    return provideSyncJobDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideSyncJobDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideSyncJobDaoFactory(databaseProvider);
  }

  public static SyncJobDao provideSyncJobDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSyncJobDao(database));
  }
}
