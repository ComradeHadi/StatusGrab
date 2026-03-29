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
public final class GetAllDownloadsUseCase_Factory implements Factory<GetAllDownloadsUseCase> {
  private final Provider<DownloadRepository> downloadRepositoryProvider;

  public GetAllDownloadsUseCase_Factory(Provider<DownloadRepository> downloadRepositoryProvider) {
    this.downloadRepositoryProvider = downloadRepositoryProvider;
  }

  @Override
  public GetAllDownloadsUseCase get() {
    return newInstance(downloadRepositoryProvider.get());
  }

  public static GetAllDownloadsUseCase_Factory create(
      Provider<DownloadRepository> downloadRepositoryProvider) {
    return new GetAllDownloadsUseCase_Factory(downloadRepositoryProvider);
  }

  public static GetAllDownloadsUseCase newInstance(DownloadRepository downloadRepository) {
    return new GetAllDownloadsUseCase(downloadRepository);
  }
}
