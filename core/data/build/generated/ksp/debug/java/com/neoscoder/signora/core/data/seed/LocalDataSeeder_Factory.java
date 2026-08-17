package com.neoscoder.signora.core.data.seed;

import com.neoscoder.signora.core.model.repository.AppConfigRepository;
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
public final class LocalDataSeeder_Factory implements Factory<LocalDataSeeder> {
  private final Provider<AppConfigRepository> appConfigRepositoryProvider;

  private LocalDataSeeder_Factory(Provider<AppConfigRepository> appConfigRepositoryProvider) {
    this.appConfigRepositoryProvider = appConfigRepositoryProvider;
  }

  @Override
  public LocalDataSeeder get() {
    return newInstance(appConfigRepositoryProvider.get());
  }

  public static LocalDataSeeder_Factory create(
      Provider<AppConfigRepository> appConfigRepositoryProvider) {
    return new LocalDataSeeder_Factory(appConfigRepositoryProvider);
  }

  public static LocalDataSeeder newInstance(AppConfigRepository appConfigRepository) {
    return new LocalDataSeeder(appConfigRepository);
  }
}
