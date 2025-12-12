package com.example.test_task.applicationList.presentation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.mvikotlin.core.instancekeeper.getStore
import com.arkivanov.mvikotlin.extensions.coroutines.labels
import com.arkivanov.mvikotlin.extensions.coroutines.stateFlow
import com.example.test_task.core.base.models.ApplicationVO
import com.example.test_task.core.base.utils.componentScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ApplicationListComponentImpl @AssistedInject constructor(
    private val applicationListStoreFactory: ApplicationListStoreFactory,
    @Assisted("onOpenDetails") private val onOpenDetails: (ApplicationVO) -> Unit,
    @Assisted("componentContext") componentContext: ComponentContext
) : ApplicationListComponent, ComponentContext by componentContext {

    private val store = instanceKeeper.getStore { applicationListStoreFactory.create() }
    private val scope = componentScope()

    init {
        scope.launch {
            initData()
            store.labels.collect {
                when (it) {
                    is ApplicationListStore.Label.OpenDetails -> {
                        onOpenDetails(it.application)
                    }
                }
            }
        }
    }

    override fun initData() {
        store.accept(ApplicationListStore.Intent.Init)
    }

    override fun onClickApplication(application: ApplicationVO) {
        store.accept(ApplicationListStore.Intent.ClickApplication(application))
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override val state: StateFlow<ApplicationListStore.State> = store.stateFlow

    @AssistedFactory
    interface Factory {
        fun create(
            @Assisted("onOpenDetails") onOpenDetails: (ApplicationVO) -> Unit,
            @Assisted("componentContext") componentContext: ComponentContext
        ): ApplicationListComponentImpl
    }
}