package com.example.ipakyulimobilecardsscreen.di.module

import com.example.ipakyulimobilecardsscreen.domain.usecase.GetBankingServicesUseCase
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetCardsUseCase
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetTransactionHistoryUseCase
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetUsefulUseCase
import com.example.ipakyulimobilecardsscreen.domain.usecase.impl.GetBankingServicesUseCaseImpl
import com.example.ipakyulimobilecardsscreen.domain.usecase.impl.GetCardsUseCaseImpl
import com.example.ipakyulimobilecardsscreen.domain.usecase.impl.GetTransactionHistoryUseCaseImpl
import com.example.ipakyulimobilecardsscreen.domain.usecase.impl.GetUsefulUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
interface UseCaseModule {
    @Binds
    fun bindGetCardsUseCase(impl: GetCardsUseCaseImpl): GetCardsUseCase

    @Binds
    fun bindGetBankingServicesUseCase(impl: GetBankingServicesUseCaseImpl): GetBankingServicesUseCase

    @Binds
    fun bindGetUsefulUseCase(impl: GetUsefulUseCaseImpl): GetUsefulUseCase

    @Binds
    fun bindGetTransactionHistoryUseCase(impl: GetTransactionHistoryUseCaseImpl): GetTransactionHistoryUseCase
}