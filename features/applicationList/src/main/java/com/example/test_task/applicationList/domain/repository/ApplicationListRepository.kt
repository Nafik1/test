package com.example.test_task.applicationList.domain.repository

import com.example.test_task.core.base.models.ApplicationVO

interface ApplicationListRepository {
    suspend fun getApplicationList(): List<ApplicationVO>
}