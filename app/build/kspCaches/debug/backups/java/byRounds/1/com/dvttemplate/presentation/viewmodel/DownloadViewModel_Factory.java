package com.dvttemplate.presentation.viewmodel;

import com.dvttemplate.domain.usecase.DeleteDownloadUseCase;
import com.dvttemplate.domain.usecase.GetAllDownloadsUseCase;
import com.dvttemplate.domain.usecase.GetDownloadsUseCase;
import com.dvttemplate.domain.usecase.GetShareUriUseCase;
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
public final class DownloadViewModel_Factory implements Factory<DownloadViewModel> {
  private final Provider<GetDownloadsUseCase> getDownloadsUseCaseProvider;

  private final Provider<GetAllDownloadsUseCase> getAllDownloadsUseCaseProvider;

  private final Provider<DeleteDownloadUseCase> deleteDownloadUseCaseProvider;

  private final Provider<GetShareUriUseCase> getShareUriUseCaseProvider;

  public DownloadViewModel_Factory(Provider<GetDownloadsUseCase> getDownloadsUseCaseProvider,
      Provider<GetAllDownloadsUseCase> getAllDownloadsUseCaseProvider,
      Provider<DeleteDownloadUseCase> deleteDownloadUseCaseProvider,
      Provider<GetShareUriUseCase> getShareUriUseCaseProvider) {
    this.getDownloadsUseCaseProvider = getDownloadsUseCaseProvider;
    this.getAllDownloadsUseCaseProvider = getAllDownloadsUseCaseProvider;
    this.deleteDownloadUseCaseProvider = deleteDownloadUseCaseProvider;
    this.getShareUriUseCaseProvider = getShareUriUseCaseProvider;
  }

  @Override
  public DownloadViewModel get() {
    return newInstance(getDownloadsUseCaseProvider.get(), getAllDownloadsUseCaseProvider.get(), deleteDownloadUseCaseProvider.get(), getShareUriUseCaseProvider.get());
  }

  public static DownloadViewModel_Factory create(
      Provider<GetDownloadsUseCase> getDownloadsUseCaseProvider,
      Provider<GetAllDownloadsUseCase> getAllDownloadsUseCaseProvider,
      Provider<DeleteDownloadUseCase> deleteDownloadUseCaseProvider,
      Provider<GetShareUriUseCase> getShareUriUseCaseProvider) {
    return new DownloadViewModel_Factory(getDownloadsUseCaseProvider, getAllDownloadsUseCaseProvider, deleteDownloadUseCaseProvider, getShareUriUseCaseProvider);
  }

  public static DownloadViewModel newInstance(GetDownloadsUseCase getDownloadsUseCase,
      GetAllDownloadsUseCase getAllDownloadsUseCase, DeleteDownloadUseCase deleteDownloadUseCase,
      GetShareUriUseCase getShareUriUseCase) {
    return new DownloadViewModel(getDownloadsUseCase, getAllDownloadsUseCase, deleteDownloadUseCase, getShareUriUseCase);
  }
}
