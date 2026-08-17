package com.neoscoder.signora.feature.onboarding;

import com.neoscoder.signora.feature.onboarding.domain.RegisterDeviceUseCase;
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<RegisterDeviceUseCase> registerDeviceUseCaseProvider;

  private OnboardingViewModel_Factory(
      Provider<RegisterDeviceUseCase> registerDeviceUseCaseProvider) {
    this.registerDeviceUseCaseProvider = registerDeviceUseCaseProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(registerDeviceUseCaseProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      Provider<RegisterDeviceUseCase> registerDeviceUseCaseProvider) {
    return new OnboardingViewModel_Factory(registerDeviceUseCaseProvider);
  }

  public static OnboardingViewModel newInstance(RegisterDeviceUseCase registerDeviceUseCase) {
    return new OnboardingViewModel(registerDeviceUseCase);
  }
}
