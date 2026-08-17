package com.neoscoder.signora.core.data.repository;

import com.neoscoder.signora.core.database.dao.ScheduleDao;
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
public final class ScheduleRepositoryImpl_Factory implements Factory<ScheduleRepositoryImpl> {
  private final Provider<ScheduleDao> scheduleDaoProvider;

  private ScheduleRepositoryImpl_Factory(Provider<ScheduleDao> scheduleDaoProvider) {
    this.scheduleDaoProvider = scheduleDaoProvider;
  }

  @Override
  public ScheduleRepositoryImpl get() {
    return newInstance(scheduleDaoProvider.get());
  }

  public static ScheduleRepositoryImpl_Factory create(Provider<ScheduleDao> scheduleDaoProvider) {
    return new ScheduleRepositoryImpl_Factory(scheduleDaoProvider);
  }

  public static ScheduleRepositoryImpl newInstance(ScheduleDao scheduleDao) {
    return new ScheduleRepositoryImpl(scheduleDao);
  }
}
