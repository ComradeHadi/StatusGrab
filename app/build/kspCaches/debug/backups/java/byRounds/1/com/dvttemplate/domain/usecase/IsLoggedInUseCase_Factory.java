package com.dvttemplate.domain.usecase;

import com.dvttemplate.domain.repository.AuthRepository;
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
public final class IsLoggedInUseCase_Factory implements Factory<IsLoggedInUseCase> {
  private final Provider<AuthRepository> authRepositoryProvider;

  public IsLoggedInUseCase_Factory(Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public IsLoggedInUseCase get() {
    return newInstance(authRepositoryProvider.get());
  }

  public static IsLoggedInUseCase_Factory create(Provider<AuthRepository> authRepositoryProvider) {
    return new IsLoggedInUseCase_Factory(authRepositoryProvider);
  }

  public static IsLoggedInUseCase newInstance(AuthRepository authRepository) {
    return new IsLoggedInUseCase(authRepository);
  }
}
