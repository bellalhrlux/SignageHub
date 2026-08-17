package com.neoscoder.signora.core.device;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class AndroidBootManager_Factory implements Factory<AndroidBootManager> {
  private final Provider<Context> contextProvider;

  private final Provider<KioskManager> kioskManagerProvider;

  private AndroidBootManager_Factory(Provider<Context> contextProvider,
      Provider<KioskManager> kioskManagerProvider) {
    this.contextProvider = contextProvider;
    this.kioskManagerProvider = kioskManagerProvider;
  }

  @Override
  public AndroidBootManager get() {
    return newInstance(contextProvider.get(), kioskManagerProvider.get());
  }

  public static AndroidBootManager_Factory create(Provider<Context> contextProvider,
      Provider<KioskManager> kioskManagerProvider) {
    return new AndroidBootManager_Factory(contextProvider, kioskManagerProvider);
  }

  public static AndroidBootManager newInstance(Context context, KioskManager kioskManager) {
    return new AndroidBootManager(context, kioskManager);
  }
}
