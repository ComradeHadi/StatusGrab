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
public final class SaveStatusFolderUriUseCase_Factory implements Factory<SaveStatusFolderUriUseCase> {
  private final Provider<StatusRepository> statusRepositoryProvider;

  public SaveStatusFolderUriUseCase_Factory(Provider<StatusRepository> statusRepositoryProvider) {
    this.statusRepositoryProvider = statusRepositoryProvider;
  }

  @Override
  public SaveStatusFolderUriUseCase get() {
    return newInstance(statusRepositoryProvider.get());
  }

  public static SaveStatusFolderUriUseCase_Factory create(
      Provider<StatusRepository> statusRepositoryProvider) {
    return new SaveStatusFolderUriUseCase_Factory(statusRepositoryProvider);
  }

  public static SaveStatusFolderUriUseCase newInstance(StatusRepository statusRepository) {
    return new SaveStatusFolderUriUseCase(statusRepository);
  }
}
