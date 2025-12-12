package com.example.test_task.applicationDetails.presentation

import android.content.Context
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.mvikotlin.core.instancekeeper.getStore
import com.arkivanov.mvikotlin.extensions.coroutines.stateFlow
import com.example.test_task.core.base.models.ApplicationVO
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.StateFlow

class ApplicationDetailsComponentImpl @AssistedInject constructor(
    private val detailsStoreFactory: ApplicationDetailsStoreFactory,
    @Assisted("application") private val application: ApplicationVO,
    @Assisted("componentContext") componentContext: ComponentContext
) : ApplicationDetailsComponent, ComponentContext by componentContext {

    private val store = instanceKeeper.getStore { detailsStoreFactory.create(application) }

    override fun openApplication(packageName: String, context: Context) {
        store.accept(ApplicationDetailsStore.Intent.OpenApplication(packageName, context))
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override val state: StateFlow<ApplicationDetailsStore.State> = store.stateFlow

    @AssistedFactory
    interface Factory {

        fun create(
            @Assisted("application") application: ApplicationVO,
            @Assisted("componentContext") componentContext: ComponentContext
        ): ApplicationDetailsComponentImpl
    }
}