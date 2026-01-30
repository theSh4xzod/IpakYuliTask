package com.example.ipakyulimobilecardsscreen.domain.usecase.impl

import com.example.ipakyulimobilecardsscreen.domain.repository.ServiceRepository
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetBankingServicesUseCase
import javax.inject.Inject

class GetBankingServicesUseCaseImpl @Inject constructor(
    private val repository: ServiceRepository

) : GetBankingServicesUseCase {
    override suspend fun invoke() = repository.getBankingServices()
}