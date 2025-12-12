package com.example.test_task.root

import android.os.Parcelable
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import com.example.test_task.applicationDetails.presentation.ApplicationDetailsComponentImpl
import com.example.test_task.applicationList.presentation.ApplicationListComponentImpl
import com.example.test_task.core.base.models.ApplicationVO
import com.example.test_task.root.RootComponent.Child.ApplicationDetails
import com.example.test_task.root.RootComponent.Child.ApplicationList
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import kotlinx.parcelize.Parcelize

class RootComponentImpl @AssistedInject constructor(
    private val applicationListComponentImpl: ApplicationListComponentImpl.Factory,
    private val applicationDetailsComponentImpl: ApplicationDetailsComponentImpl.Factory,
    @Assisted("componentContext") componentContext: ComponentContext
) : RootComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()

    override val stack: Value<ChildStack<*, RootComponent.Child>> = childStack(
        source = navigation,
        initialConfiguration = Config.ApplicationList,
        handleBackButton = true,
        childFactory = ::child
    )

    private fun child(
        config: Config,
        componentContext: ComponentContext
    ): RootComponent.Child {
        return when (config) {
            Config.ApplicationList -> {
                val component = applicationListComponentImpl.create(
                    componentContext = componentContext,
                    onOpenDetails = {
                        navigation.push(Config.ApplicationDetails(it))
                    }
                )
                ApplicationList(component)
            }

            is Config.ApplicationDetails -> {
                val component = applicationDetailsComponentImpl.create(
                    application = config.application,
                    componentContext = componentContext
                )
                ApplicationDetails(component)
            }
        }
    }

    sealed interface Config : Parcelable {

        @Parcelize
        data object ApplicationList : Config

        @Parcelize
        data class ApplicationDetails(val application: ApplicationVO) : Config
    }

    @AssistedFactory
    interface Factory {

        fun create(
            @Assisted("componentContext") componentContext: ComponentContext
        ): RootComponentImpl
    }
}