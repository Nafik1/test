package com.example.test_task.applicationList.presentation

import com.arkivanov.mvikotlin.core.store.Reducer
import com.arkivanov.mvikotlin.core.store.Store
import com.arkivanov.mvikotlin.core.store.StoreFactory
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineBootstrapper
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor
import com.example.test_task.core.base.models.ApplicationVO
import com.example.test_task.applicationList.domain.usecases.GetApplicationListUseCase
import com.example.test_task.applicationList.presentation.ApplicationListStoreFactory.Msg.ChangeApplicationList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject


interface ApplicationListStore :
    Store<ApplicationListStore.Intent, ApplicationListStore.State, ApplicationListStore.Label> {

    sealed interface Intent {

        data object Init : Intent
        data class ClickApplication(val applicationVO: ApplicationVO) : Intent
    }

    data class State(
        val applicationList: List<ApplicationVO>? = null,
    )

    sealed interface Label {
        data class OpenDetails(val application: ApplicationVO) : Label
    }
}

class ApplicationListStoreFactory @Inject constructor(
    private val storeFactory: StoreFactory,
    private val getApplicationListUseCase: GetApplicationListUseCase
) {
    fun create(): ApplicationListStore =
        object : ApplicationListStore,
            Store<ApplicationListStore.Intent, ApplicationListStore.State, ApplicationListStore.Label> by storeFactory.create(
                name = "ApplicationListStore",
                initialState = ApplicationListStore.State(
                    applicationList = null,
                ),
                bootstrapper = BootstrapperImpl(),
                executorFactory = { ExecutorImpl() },
                reducer = ReducerImpl
            ) {}

    private sealed interface Action

    private sealed class Msg {
        data class ChangeApplicationList(val applicationList: List<ApplicationVO>) : Msg()
    }

    private class BootstrapperImpl : CoroutineBootstrapper<Action>() {
        override fun invoke() {
        }
    }

    private inner class ExecutorImpl() :
        CoroutineExecutor<ApplicationListStore.Intent, Action, ApplicationListStore.State, Msg, ApplicationListStore.Label>() {
        override fun executeIntent(
            intent: ApplicationListStore.Intent,
            getState: () -> ApplicationListStore.State
        ) {
            when (intent) {
                is ApplicationListStore.Intent.Init -> {
                    scope.launch {
                        val result = withContext(Dispatchers.IO) {
                            getApplicationListUseCase.invoke()
                        }
                        dispatch(ChangeApplicationList(result))
                    }
                }

                is ApplicationListStore.Intent.ClickApplication -> {
                    publish(ApplicationListStore.Label.OpenDetails(intent.applicationVO))
                }
            }
        }

    }

    private object ReducerImpl : Reducer<ApplicationListStore.State, Msg> {
        override fun ApplicationListStore.State.reduce(msg: Msg): ApplicationListStore.State =
            when (msg) {
                is Msg.ChangeApplicationList -> {
                    copy(applicationList = msg.applicationList)
                }
            }
    }
}