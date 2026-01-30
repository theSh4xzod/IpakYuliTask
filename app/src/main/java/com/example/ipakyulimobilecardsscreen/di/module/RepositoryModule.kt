package com.example.ipakyulimobilecardsscreen.di.module

import com.example.ipakyulimobilecardsscreen.data.repository.AccountRepositoryImpl
import com.example.ipakyulimobilecardsscreen.data.repository.ServiceRepositoryImpl
import com.example.ipakyulimobilecardsscreen.domain.repository.AccountRepository
import com.example.ipakyulimobilecardsscreen.domain.repository.ServiceRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    fun bindCardRepository(accountRepositoryImpl: AccountRepositoryImpl): AccountRepository

    @Binds
    fun bindServiceRepository(serviceRepositoryImpl: ServiceRepositoryImpl): ServiceRepository
}