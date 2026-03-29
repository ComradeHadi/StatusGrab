package com.dvttemplate.presentation.viewmodel;

import com.dvttemplate.domain.usecase.GetStatusesUseCase;
import com.dvttemplate.domain.usecase.HasStatusFolderAccessUseCase;
import com.dvttemplate.domain.usecase.SaveStatusFolderUriUseCase;
import com.dvttemplate.domain.usecase.SaveStatusUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GetStatusesUseCase> getStatusesUseCaseProvider;

  private final Provider<SaveStatusUseCase> saveStatusUseCaseProvider;

  private final Provider<HasStatusFolderAccessUseCase> hasStatusFolderAccessUseCaseProvider;

  private final Provider<SaveStatusFolderUriUseCase> saveStatusFolderUriUseCaseProvider;

  public HomeViewModel_Factory(Provider<GetStatusesUseCase> getStatusesUseCaseProvider,
      Provider<SaveStatusUseCase> saveStatusUseCaseProvider,
      Provider<HasStatusFolderAccessUseCase> hasStatusFolderAccessUseCaseProvider,
      Provider<SaveStatusFolderUriUseCase> saveStatusFolderUriUseCaseProvider) {
    this.getStatusesUseCaseProvider = getStatusesUseCaseProvider;
    this.saveStatusUseCaseProvider = saveStatusUseCaseProvider;
    this.hasStatusFolderAccessUseCaseProvider = hasStatusFolderAccessUseCaseProvider;
    this.saveStatusFolderUriUseCaseProvider = saveStatusFolderUriUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(getStatusesUseCaseProvider.get(), saveStatusUseCaseProvider.get(), hasStatusFolderAccessUseCaseProvider.get(), saveStatusFolderUriUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<GetStatusesUseCase> getStatusesUseCaseProvider,
      Provider<SaveStatusUseCase> saveStatusUseCaseProvider,
      Provider<HasStatusFolderAccessUseCase> hasStatusFolderAccessUseCaseProvider,
      Provider<SaveStatusFolderUriUseCase> saveStatusFolderUriUseCaseProvider) {
    return new HomeViewModel_Factory(getStatusesUseCaseProvider, saveStatusUseCaseProvider, hasStatusFolderAccessUseCaseProvider, saveStatusFolderUriUseCaseProvider);
  }

  public static HomeViewModel newInstance(GetStatusesUseCase getStatusesUseCase,
      SaveStatusUseCase saveStatusUseCase,
      HasStatusFolderAccessUseCase hasStatusFolderAccessUseCase,
      SaveStatusFolderUriUseCase saveStatusFolderUriUseCase) {
    return new HomeViewModel(getStatusesUseCase, saveStatusUseCase, hasStatusFolderAccessUseCase, saveStatusFolderUriUseCase);
  }
}
