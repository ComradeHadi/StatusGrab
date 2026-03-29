package com.dvttemplate.presentation.viewmodel;

import com.dvttemplate.domain.repository.SettingsRepository;
import com.dvttemplate.domain.usecase.ClearCacheUseCase;
import com.dvttemplate.domain.usecase.GetCurrentUserUseCase;
import com.dvttemplate.domain.usecase.HasStatusFolderAccessUseCase;
import com.dvttemplate.domain.usecase.LogoutUseCase;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider;

  private final Provider<LogoutUseCase> logoutUseCaseProvider;

  private final Provider<ClearCacheUseCase> clearCacheUseCaseProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<HasStatusFolderAccessUseCase> hasStatusFolderAccessUseCaseProvider;

  public SettingsViewModel_Factory(Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider,
      Provider<ClearCacheUseCase> clearCacheUseCaseProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<HasStatusFolderAccessUseCase> hasStatusFolderAccessUseCaseProvider) {
    this.getCurrentUserUseCaseProvider = getCurrentUserUseCaseProvider;
    this.logoutUseCaseProvider = logoutUseCaseProvider;
    this.clearCacheUseCaseProvider = clearCacheUseCaseProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.hasStatusFolderAccessUseCaseProvider = hasStatusFolderAccessUseCaseProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(getCurrentUserUseCaseProvider.get(), logoutUseCaseProvider.get(), clearCacheUseCaseProvider.get(), settingsRepositoryProvider.get(), hasStatusFolderAccessUseCaseProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider,
      Provider<ClearCacheUseCase> clearCacheUseCaseProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<HasStatusFolderAccessUseCase> hasStatusFolderAccessUseCaseProvider) {
    return new SettingsViewModel_Factory(getCurrentUserUseCaseProvider, logoutUseCaseProvider, clearCacheUseCaseProvider, settingsRepositoryProvider, hasStatusFolderAccessUseCaseProvider);
  }

  public static SettingsViewModel newInstance(GetCurrentUserUseCase getCurrentUserUseCase,
      LogoutUseCase logoutUseCase, ClearCacheUseCase clearCacheUseCase,
      SettingsRepository settingsRepository,
      HasStatusFolderAccessUseCase hasStatusFolderAccessUseCase) {
    return new SettingsViewModel(getCurrentUserUseCase, logoutUseCase, clearCacheUseCase, settingsRepository, hasStatusFolderAccessUseCase);
  }
}
