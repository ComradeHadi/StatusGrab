package com.dvttemplate.presentation.viewmodel;

import com.dvttemplate.domain.usecase.LoginUserUseCase;
import com.dvttemplate.domain.usecase.RegisterUserUseCase;
import com.dvttemplate.domain.usecase.VerifyOtpUseCase;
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<RegisterUserUseCase> registerUserUseCaseProvider;

  private final Provider<LoginUserUseCase> loginUserUseCaseProvider;

  private final Provider<VerifyOtpUseCase> verifyOtpUseCaseProvider;

  public AuthViewModel_Factory(Provider<RegisterUserUseCase> registerUserUseCaseProvider,
      Provider<LoginUserUseCase> loginUserUseCaseProvider,
      Provider<VerifyOtpUseCase> verifyOtpUseCaseProvider) {
    this.registerUserUseCaseProvider = registerUserUseCaseProvider;
    this.loginUserUseCaseProvider = loginUserUseCaseProvider;
    this.verifyOtpUseCaseProvider = verifyOtpUseCaseProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(registerUserUseCaseProvider.get(), loginUserUseCaseProvider.get(), verifyOtpUseCaseProvider.get());
  }

  public static AuthViewModel_Factory create(
      Provider<RegisterUserUseCase> registerUserUseCaseProvider,
      Provider<LoginUserUseCase> loginUserUseCaseProvider,
      Provider<VerifyOtpUseCase> verifyOtpUseCaseProvider) {
    return new AuthViewModel_Factory(registerUserUseCaseProvider, loginUserUseCaseProvider, verifyOtpUseCaseProvider);
  }

  public static AuthViewModel newInstance(RegisterUserUseCase registerUserUseCase,
      LoginUserUseCase loginUserUseCase, VerifyOtpUseCase verifyOtpUseCase) {
    return new AuthViewModel(registerUserUseCase, loginUserUseCase, verifyOtpUseCase);
  }
}
