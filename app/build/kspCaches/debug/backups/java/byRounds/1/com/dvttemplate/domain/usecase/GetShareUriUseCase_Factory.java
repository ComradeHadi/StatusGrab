package com.dvttemplate.domain.usecase;

import com.dvttemplate.domain.repository.DownloadRepository;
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
public final class GetShareUriUseCase_Factory implements Factory<GetShareUriUseCase> {
  private final Provider<DownloadRepository> downloadRepositoryProvider;

  public GetShareUriUseCase_Factory(Provider<DownloadRepository> downloadRepositoryProvider) {
    this.downloadRepositoryProvider = downloadRepositoryProvider;
  }

  @Override
  public GetShareUriUseCase get() {
    return newInstance(downloadRepositoryProvider.get());
  }

  public static GetShareUriUseCase_Factory create(
      Provider<DownloadRepository> downloadRepositoryProvider) {
    return new GetShareUriUseCase_Factory(downloadRepositoryProvider);
  }

  public static GetShareUriUseCase newInstance(DownloadRepository downloadRepository) {
    return new GetShareUriUseCase(downloadRepository);
  }
}
