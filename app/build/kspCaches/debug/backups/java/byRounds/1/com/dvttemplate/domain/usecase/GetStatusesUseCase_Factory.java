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
public final class GetStatusesUseCase_Factory implements Factory<GetStatusesUseCase> {
  private final Provider<StatusRepository> statusRepositoryProvider;

  public GetStatusesUseCase_Factory(Provider<StatusRepository> statusRepositoryProvider) {
    this.statusRepositoryProvider = statusRepositoryProvider;
  }

  @Override
  public GetStatusesUseCase get() {
    return newInstance(statusRepositoryProvider.get());
  }

  public static GetStatusesUseCase_Factory create(
      Provider<StatusRepository> statusRepositoryProvider) {
    return new GetStatusesUseCase_Factory(statusRepositoryProvider);
  }

  public static GetStatusesUseCase newInstance(StatusRepository statusRepository) {
    return new GetStatusesUseCase(statusRepository);
  }
}
