package com.neoscoder.signora.core.database;

import com.neoscoder.signora.core.database.dao.MediaFileDao;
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
public final class DatabaseModule_ProvideMediaFileDaoFactory implements Factory<MediaFileDao> {
  private final Provider<AppDatabase> databaseProvider;

  private DatabaseModule_ProvideMediaFileDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public MediaFileDao get() {
    return provideMediaFileDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideMediaFileDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideMediaFileDaoFactory(databaseProvider);
  }

  public static MediaFileDao provideMediaFileDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMediaFileDao(database));
  }
}
