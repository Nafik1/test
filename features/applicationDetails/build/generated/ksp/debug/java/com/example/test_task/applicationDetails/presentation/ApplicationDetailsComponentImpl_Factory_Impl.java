package com.example.test_task.applicationDetails.presentation;

import com.arkivanov.decompose.ComponentContext;
import com.example.test_task.core.base.models.ApplicationVO;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ApplicationDetailsComponentImpl_Factory_Impl implements ApplicationDetailsComponentImpl.Factory {
  private final ApplicationDetailsComponentImpl_Factory delegateFactory;

  ApplicationDetailsComponentImpl_Factory_Impl(
      ApplicationDetailsComponentImpl_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public ApplicationDetailsComponentImpl create(ApplicationVO application,
      ComponentContext componentContext) {
    return delegateFactory.get(application, componentContext);
  }

  public static Provider<ApplicationDetailsComponentImpl.Factory> create(
      ApplicationDetailsComponentImpl_Factory delegateFactory) {
    return InstanceFactory.create(new ApplicationDetailsComponentImpl_Factory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<ApplicationDetailsComponentImpl.Factory> createFactoryProvider(
      ApplicationDetailsComponentImpl_Factory delegateFactory) {
    return InstanceFactory.create(new ApplicationDetailsComponentImpl_Factory_Impl(delegateFactory));
  }
}
