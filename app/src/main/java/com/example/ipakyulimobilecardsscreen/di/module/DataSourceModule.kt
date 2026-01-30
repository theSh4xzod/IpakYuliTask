package com.example.ipakyulimobilecardsscreen.di.module

import com.example.ipakyulimobilecardsscreen.data.remote.source.RemoteDataSource
import com.example.ipakyulimobilecardsscreen.data.remote.source.RemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface DataSourceModule {
    @Binds
    fun bindRemoteDataSource(impl: RemoteDataSourceImpl): RemoteDataSource
}