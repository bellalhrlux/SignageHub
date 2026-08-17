package com.neoscoder.signora.core.security;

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
public final class KeystoreSecureStorage_Factory implements Factory<KeystoreSecureStorage> {
  private final Provider<Context> contextProvider;

  private KeystoreSecureStorage_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public KeystoreSecureStorage get() {
    return newInstance(contextProvider.get());
  }

  public static KeystoreSecureStorage_Factory create(Provider<Context> contextProvider) {
    return new KeystoreSecureStorage_Factory(contextProvider);
  }

  public static KeystoreSecureStorage newInstance(Context context) {
    return new KeystoreSecureStorage(context);
  }
}
