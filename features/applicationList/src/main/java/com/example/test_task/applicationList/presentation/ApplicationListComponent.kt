package com.example.test_task.applicationList.presentation

import com.example.test_task.core.base.models.ApplicationVO
import kotlinx.coroutines.flow.StateFlow

interface ApplicationListComponent {

    val state: StateFlow<ApplicationListStore.State>

    fun initData()

    fun onClickApplication(application: ApplicationVO)
}