package com.example.test_task.applicationList.domain.usecases

import com.example.test_task.applicationList.domain.repository.ApplicationListRepository
import javax.inject.Inject

class GetApplicationListUseCase @Inject constructor(
    private val applicationListRepository: ApplicationListRepository
) {
    suspend operator fun invoke() = applicationListRepository.getApplicationList()
}