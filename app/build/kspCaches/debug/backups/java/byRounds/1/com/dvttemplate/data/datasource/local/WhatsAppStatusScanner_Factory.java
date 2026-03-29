package com.dvttemplate.data.datasource.local;

import android.content.Context;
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
public final class WhatsAppStatusScanner_Factory implements Factory<WhatsAppStatusScanner> {
  private final Provider<Context> contextProvider;

  public WhatsAppStatusScanner_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public WhatsAppStatusScanner get() {
    return newInstance(contextProvider.get());
  }

  public static WhatsAppStatusScanner_Factory create(Provider<Context> contextProvider) {
    return new WhatsAppStatusScanner_Factory(contextProvider);
  }

  public static WhatsAppStatusScanner newInstance(Context context) {
    return new WhatsAppStatusScanner(context);
  }
}
