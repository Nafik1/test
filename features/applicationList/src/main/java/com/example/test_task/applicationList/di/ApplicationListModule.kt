package com.example.test_task.applicationList.di

import android.content.Context
import android.content.pm.PackageManager
import com.arkivanov.mvikotlin.core.store.StoreFactory
import com.arkivanov.mvikotlin.main.store.DefaultStoreFactory
import com.example.test_task.applicationList.data.ApplicationListRepositoryImpl
import com.example.test_task.applicationList.domain.repository.ApplicationListRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface ApplicationListModule {

    @Singleton
    @Binds
    fun bindApplicationListRepository(impl: ApplicationListRepositoryImpl): ApplicationListRepository

    companion object {

        @Singleton
        @Provides
        fun provideStoreFactory(): StoreFactory = DefaultStoreFactory()

        @Singleton
        @Provides
        fun providePackageManager(
            @ApplicationContext context: Context
        ): PackageManager = context.packageManager
    }
}