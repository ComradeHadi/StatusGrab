package com.dvttemplate.data.repository;

import android.content.Context;
import com.dvttemplate.data.datasource.local.PreferenceHelper;
import com.dvttemplate.data.datasource.local.WhatsAppStatusScanner;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class StatusRepositoryImpl_Factory implements Factory<StatusRepositoryImpl> {
  private final Provider<Context> contextProvider;

  private final Provider<WhatsAppStatusScanner> scannerProvider;

  private final Provider<PreferenceHelper> prefsProvider;

  public StatusRepositoryImpl_Factory(Provider<Context> contextProvider,
      Provider<WhatsAppStatusScanner> scannerProvider, Provider<PreferenceHelper> prefsProvider) {
    this.contextProvider = contextProvider;
    this.scannerProvider = scannerProvider;
    this.prefsProvider = prefsProvider;
  }

  @Override
  public StatusRepositoryImpl get() {
    return newInstance(contextProvider.get(), scannerProvider.get(), prefsProvider.get());
  }

  public static StatusRepositoryImpl_Factory create(Provider<Context> contextProvider,
      Provider<WhatsAppStatusScanner> scannerProvider, Provider<PreferenceHelper> prefsProvider) {
    return new StatusRepositoryImpl_Factory(contextProvider, scannerProvider, prefsProvider);
  }

  public static StatusRepositoryImpl newInstance(Context context, WhatsAppStatusScanner scanner,
      PreferenceHelper prefs) {
    return new StatusRepositoryImpl(context, scanner, prefs);
  }
}
