package com.example.test_task.applicationList.data

import android.content.pm.PackageManager
import com.example.test_task.applicationList.domain.repository.ApplicationListRepository
import com.example.test_task.core.base.models.ApplicationVO
import com.example.test_task.core.base.utils.getAllApplications
import com.example.test_task.core.base.utils.getApkChecksum
import javax.inject.Inject

class ApplicationListRepositoryImpl @Inject constructor(
    private val packageManager: PackageManager
) : ApplicationListRepository {

    override suspend fun getApplicationList(): List<ApplicationVO> {
        return packageManager.getAllApplications().map {
            val checkSum = packageManager.getApkChecksum(it.packageName)
            ApplicationVO(
                name = it.name,
                packageName = it.packageName,
                version = it.version,
                category = it.category,
                icon = it.icon,
                apkChecksum = checkSum ?: ""
            )
        }
    }
}