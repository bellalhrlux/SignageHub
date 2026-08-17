package com.neoscoder.signora.core.device;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AndroidKioskManager_Factory implements Factory<AndroidKioskManager> {
  private final Provider<Context> contextProvider;

  private AndroidKioskManager_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public AndroidKioskManager get() {
    return newInstance(contextProvider.get());
  }

  public static AndroidKioskManager_Factory create(Provider<Context> contextProvider) {
    return new AndroidKioskManager_Factory(contextProvider);
  }

  public static AndroidKioskManager newInstance(Context context) {
    return new AndroidKioskManager(context);
  }
}
