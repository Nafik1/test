package com.example.test_task.root

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.extensions.compose.jetpack.stack.Children
import com.example.test_task.applicationDetails.presentation.ApplicationDetailsScreen
import com.example.test_task.applicationList.presentation.ApplicationListScreen

@Composable
fun RootContent(component: RootComponent) {

    Children(stack = component.stack) {
        when (val instance = it.instance) {
            is RootComponent.Child.ApplicationList -> {
                ApplicationListScreen(component = instance.component)
            }

            is RootComponent.Child.ApplicationDetails -> {
                ApplicationDetailsScreen(component = instance.component)
            }
        }
    }
}