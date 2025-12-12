package com.example.test_task.root

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import com.example.test_task.applicationDetails.presentation.ApplicationDetailsComponent
import com.example.test_task.applicationList.presentation.ApplicationListComponent

interface RootComponent {

    val stack: Value<ChildStack<*, Child>>

    sealed interface Child {
        data class ApplicationList(val component: ApplicationListComponent) : Child
        data class ApplicationDetails(val component: ApplicationDetailsComponent) : Child
    }
}