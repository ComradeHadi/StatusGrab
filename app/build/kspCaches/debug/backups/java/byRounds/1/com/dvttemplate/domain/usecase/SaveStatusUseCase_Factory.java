package com.dvttemplate.domain.usecase;

import com.dvttemplate.domain.repository.StatusRepository;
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
public final class SaveStatusUseCase_Factory implements Factory<SaveStatusUseCase> {
  private final Provider<StatusRepository> statusRepositoryProvider;

  public SaveStatusUseCase_Factory(Provider<StatusRepository> statusRepositoryProvider) {
    this.statusRepositoryProvider = statusRepositoryProvider;
  }

  @Override
  public SaveStatusUseCase get() {
    return newInstance(statusRepositoryProvider.get());
  }

  public static SaveStatusUseCase_Factory create(
      Provider<StatusRepository> statusRepositoryProvider) {
    return new SaveStatusUseCase_Factory(statusRepositoryProvider);
  }

  public static SaveStatusUseCase newInstance(StatusRepository statusRepository) {
    return new SaveStatusUseCase(statusRepository);
  }
}
