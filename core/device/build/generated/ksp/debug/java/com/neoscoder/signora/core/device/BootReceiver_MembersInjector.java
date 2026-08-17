package com.neoscoder.signora.core.device;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;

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
public final class BootReceiver_MembersInjector implements MembersInjector<BootReceiver> {
  private final Provider<BootManager> bootManagerProvider;

  private BootReceiver_MembersInjector(Provider<BootManager> bootManagerProvider) {
    this.bootManagerProvider = bootManagerProvider;
  }

  @Override
  public void injectMembers(BootReceiver instance) {
    injectBootManager(instance, bootManagerProvider.get());
  }

  public static MembersInjector<BootReceiver> create(Provider<BootManager> bootManagerProvider) {
    return new BootReceiver_MembersInjector(bootManagerProvider);
  }

  @InjectedFieldSignature("com.neoscoder.signora.core.device.BootReceiver.bootManager")
  public static void injectBootManager(BootReceiver instance, BootManager bootManager) {
    instance.bootManager = bootManager;
  }
}
