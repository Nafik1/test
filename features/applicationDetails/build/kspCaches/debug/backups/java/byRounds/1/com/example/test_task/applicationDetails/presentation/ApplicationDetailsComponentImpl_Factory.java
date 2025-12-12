package com.example.test_task.applicationDetails.presentation;

import com.arkivanov.decompose.ComponentContext;
import com.example.test_task.core.base.models.ApplicationVO;
import dagger.internal.DaggerGenerated;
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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class ApplicationDetailsComponentImpl_Factory {
  private final Provider<ApplicationDetailsStoreFactory> detailsStoreFactoryProvider;

  public ApplicationDetailsComponentImpl_Factory(
      Provider<ApplicationDetailsStoreFactory> detailsStoreFactoryProvider) {
    this.detailsStoreFactoryProvider = detailsStoreFactoryProvider;
  }

  public ApplicationDetailsComponentImpl get(ApplicationVO application,
      ComponentContext componentContext) {
    return newInstance(detailsStoreFactoryProvider.get(), application, componentContext);
  }

  public static ApplicationDetailsComponentImpl_Factory create(
      Provider<ApplicationDetailsStoreFactory> detailsStoreFactoryProvider) {
    return new ApplicationDetailsComponentImpl_Factory(detailsStoreFactoryProvider);
  }

  public static ApplicationDetailsComponentImpl newInstance(
      ApplicationDetailsStoreFactory detailsStoreFactory, ApplicationVO application,
      ComponentContext componentContext) {
    return new ApplicationDetailsComponentImpl(detailsStoreFactory, application, componentContext);
  }
}
