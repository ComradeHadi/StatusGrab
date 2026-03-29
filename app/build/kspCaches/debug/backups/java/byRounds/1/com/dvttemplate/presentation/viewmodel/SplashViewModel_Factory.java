package com.dvttemplate.presentation.viewmodel;

import com.dvttemplate.domain.usecase.IsLoggedInUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "cast"
})
public final class SplashViewModel_Factory implements Factory<SplashViewModel> {
  private final Provider<IsLoggedInUseCase> isLoggedInUseCaseProvider;

  public SplashViewModel_Factory(Provider<IsLoggedInUseCase> isLoggedInUseCaseProvider) {
    this.isLoggedInUseCaseProvider = isLoggedInUseCaseProvider;
  }

  @Override
  public SplashViewModel get() {
    return newInstance(isLoggedInUseCaseProvider.get());
  }

  public static SplashViewModel_Factory create(
      Provider<IsLoggedInUseCase> isLoggedInUseCaseProvider) {
    return new SplashViewModel_Factory(isLoggedInUseCaseProvider);
  }

  public static SplashViewModel newInstance(IsLoggedInUseCase isLoggedInUseCase) {
    return new SplashViewModel(isLoggedInUseCase);
  }
}
