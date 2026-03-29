package com.dvttemplate.domain.usecase;

import com.dvttemplate.domain.repository.SettingsRepository;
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
public final class ClearCacheUseCase_Factory implements Factory<ClearCacheUseCase> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public ClearCacheUseCase_Factory(Provider<SettingsRepository> settingsRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public ClearCacheUseCase get() {
    return newInstance(settingsRepositoryProvider.get());
  }

  public static ClearCacheUseCase_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new ClearCacheUseCase_Factory(settingsRepositoryProvider);
  }

  public static ClearCacheUseCase newInstance(SettingsRepository settingsRepository) {
    return new ClearCacheUseCase(settingsRepository);
  }
}
