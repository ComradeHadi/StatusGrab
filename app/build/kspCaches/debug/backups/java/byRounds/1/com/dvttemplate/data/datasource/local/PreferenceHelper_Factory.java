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
public final class PreferenceHelper_Factory implements Factory<PreferenceHelper> {
  private final Provider<Context> contextProvider;

  public PreferenceHelper_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public PreferenceHelper get() {
    return newInstance(contextProvider.get());
  }

  public static PreferenceHelper_Factory create(Provider<Context> contextProvider) {
    return new PreferenceHelper_Factory(contextProvider);
  }

  public static PreferenceHelper newInstance(Context context) {
    return new PreferenceHelper(context);
  }
}
