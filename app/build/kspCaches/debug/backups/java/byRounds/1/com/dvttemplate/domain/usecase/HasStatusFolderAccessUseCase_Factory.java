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
public final class HasStatusFolderAccessUseCase_Factory implements Factory<HasStatusFolderAccessUseCase> {
  private final Provider<StatusRepository> statusRepositoryProvider;

  public HasStatusFolderAccessUseCase_Factory(Provider<StatusRepository> statusRepositoryProvider) {
    this.statusRepositoryProvider = statusRepositoryProvider;
  }

  @Override
  public HasStatusFolderAccessUseCase get() {
    return newInstance(statusRepositoryProvider.get());
  }

  public static HasStatusFolderAccessUseCase_Factory create(
      Provider<StatusRepository> statusRepositoryProvider) {
    return new HasStatusFolderAccessUseCase_Factory(statusRepositoryProvider);
  }

  public static HasStatusFolderAccessUseCase newInstance(StatusRepository statusRepository) {
    return new HasStatusFolderAccessUseCase(statusRepository);
  }
}
