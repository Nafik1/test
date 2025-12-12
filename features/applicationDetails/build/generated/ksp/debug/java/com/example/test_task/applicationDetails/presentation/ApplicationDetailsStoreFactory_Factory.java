package com.example.test_task.applicationDetails.presentation;

import com.arkivanov.mvikotlin.core.store.StoreFactory;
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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class ApplicationDetailsStoreFactory_Factory implements Factory<ApplicationDetailsStoreFactory> {
  private final Provider<StoreFactory> storeFactoryProvider;

  public ApplicationDetailsStoreFactory_Factory(Provider<StoreFactory> storeFactoryProvider) {
    this.storeFactoryProvider = storeFactoryProvider;
  }

  @Override
  public ApplicationDetailsStoreFactory get() {
    return newInstance(storeFactoryProvider.get());
  }

  public static ApplicationDetailsStoreFactory_Factory create(
      Provider<StoreFactory> storeFactoryProvider) {
    return new ApplicationDetailsStoreFactory_Factory(storeFactoryProvider);
  }

  public static ApplicationDetailsStoreFactory newInstance(StoreFactory storeFactory) {
    return new ApplicationDetailsStoreFactory(storeFactory);
  }
}
