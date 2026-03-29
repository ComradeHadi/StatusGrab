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
public final class GetDownloadsUseCase_Factory implements Factory<GetDownloadsUseCase> {
  private final Provider<DownloadRepository> downloadRepositoryProvider;

  public GetDownloadsUseCase_Factory(Provider<DownloadRepository> downloadRepositoryProvider) {
    this.downloadRepositoryProvider = downloadRepositoryProvider;
  }

  @Override
  public GetDownloadsUseCase get() {
    return newInstance(downloadRepositoryProvider.get());
  }

  public static GetDownloadsUseCase_Factory create(
      Provider<DownloadRepository> downloadRepositoryProvider) {
    return new GetDownloadsUseCase_Factory(downloadRepositoryProvider);
  }

  public static GetDownloadsUseCase newInstance(DownloadRepository downloadRepository) {
    return new GetDownloadsUseCase(downloadRepository);
  }
}
