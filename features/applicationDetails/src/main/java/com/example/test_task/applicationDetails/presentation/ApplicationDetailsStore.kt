package com.example.test_task.applicationDetails.presentation

import android.content.Context
import com.arkivanov.mvikotlin.core.store.Reducer
import com.arkivanov.mvikotlin.core.store.Store
import com.arkivanov.mvikotlin.core.store.StoreFactory
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineBootstrapper
import com.arkivanov.mvikotlin.extensions.coroutines.CoroutineExecutor
import com.example.test_task.core.base.models.ApplicationVO
import javax.inject.Inject


interface ApplicationDetailsStore :
    Store<ApplicationDetailsStore.Intent, ApplicationDetailsStore.State, ApplicationDetailsStore.Label> {

    sealed interface Intent {
        data class OpenApplication(
            val packageName: String,
            val context: Context
        ) : Intent
    }

    data class State(
        val application: ApplicationVO,
    )

    sealed interface Label
}

class ApplicationDetailsStoreFactory @Inject constructor(
    private val storeFactory: StoreFactory,
) {
    fun create(applicationVO: ApplicationVO): ApplicationDetailsStore =
        object : ApplicationDetailsStore,
            Store<ApplicationDetailsStore.Intent, ApplicationDetailsStore.State, ApplicationDetailsStore.Label> by storeFactory.create(
                name = "ApplicationDetailsStore",
                initialState = ApplicationDetailsStore.State(
                    application = applicationVO
                ),
                bootstrapper = BootstrapperImpl(),
                executorFactory = ::ExecutorImpl,
                reducer = ReducerImpl
            ) {}

    private sealed interface Action

    private sealed interface Msg

    private class BootstrapperImpl :
        CoroutineBootstrapper<Action>() {
        override fun invoke() {
        }
    }

    private inner class ExecutorImpl :
        CoroutineExecutor<ApplicationDetailsStore.Intent, Action, ApplicationDetailsStore.State, Msg, ApplicationDetailsStore.Label>() {
        override fun executeIntent(
            intent: ApplicationDetailsStore.Intent,
            getState: () -> ApplicationDetailsStore.State
        ) {
            when (intent) {
                is ApplicationDetailsStore.Intent.OpenApplication -> {
                    val intentApp =
                        intent.context.packageManager.getLaunchIntentForPackage(intent.packageName)
                    intentApp?.let { intent.context.startActivity(it) }
                }
            }
        }
    }

    private object ReducerImpl : Reducer<ApplicationDetailsStore.State, Msg> {
        override fun ApplicationDetailsStore.State.reduce(msg: Msg): ApplicationDetailsStore.State =
            when (msg) {
                else -> copy()
            }
    }
}