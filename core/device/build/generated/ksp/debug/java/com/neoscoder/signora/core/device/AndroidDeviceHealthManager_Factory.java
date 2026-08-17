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
public final class AndroidDeviceHealthManager_Factory implements Factory<AndroidDeviceHealthManager> {
  private final Provider<Context> contextProvider;

  private final Provider<DeviceInfoProvider> deviceInfoProvider;

  private AndroidDeviceHealthManager_Factory(Provider<Context> contextProvider,
      Provider<DeviceInfoProvider> deviceInfoProvider) {
    this.contextProvider = contextProvider;
    this.deviceInfoProvider = deviceInfoProvider;
  }

  @Override
  public AndroidDeviceHealthManager get() {
    return newInstance(contextProvider.get(), deviceInfoProvider.get());
  }

  public static AndroidDeviceHealthManager_Factory create(Provider<Context> contextProvider,
      Provider<DeviceInfoProvider> deviceInfoProvider) {
    return new AndroidDeviceHealthManager_Factory(contextProvider, deviceInfoProvider);
  }

  public static AndroidDeviceHealthManager newInstance(Context context,
      DeviceInfoProvider deviceInfoProvider) {
    return new AndroidDeviceHealthManager(context, deviceInfoProvider);
  }
}
