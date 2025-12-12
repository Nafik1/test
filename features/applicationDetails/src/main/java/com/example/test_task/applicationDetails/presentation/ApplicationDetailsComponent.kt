package com.example.test_task.applicationDetails.presentation

import android.content.Context
import kotlinx.coroutines.flow.StateFlow

interface ApplicationDetailsComponent {

    val state: StateFlow<ApplicationDetailsStore.State>

    fun openApplication(packageName: String, context: Context)
}