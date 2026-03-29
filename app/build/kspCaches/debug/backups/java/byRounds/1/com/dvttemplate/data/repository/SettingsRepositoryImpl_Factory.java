package com.dvttemplate.data.repository;

import com.dvttemplate.data.datasource.local.PreferenceHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class SettingsRepositoryImpl_Factory implements Factory<SettingsRepositoryImpl> {
  private final Provider<PreferenceHelper> prefsProvider;

  public SettingsRepositoryImpl_Factory(Provider<PreferenceHelper> prefsProvider) {
    this.prefsProvider = prefsProvider;
  }

  @Override
  public SettingsRepositoryImpl get() {
    return newInstance(prefsProvider.get());
  }

  public static SettingsRepositoryImpl_Factory create(Provider<PreferenceHelper> prefsProvider) {
    return new SettingsRepositoryImpl_Factory(prefsProvider);
  }

  public static SettingsRepositoryImpl newInstance(PreferenceHelper prefs) {
    return new SettingsRepositoryImpl(prefs);
  }
}
