package com.example.ipakyulimobilecardsscreen.domain.usecase

import com.example.ipakyulimobilecardsscreen.domain.model.BankingServices
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

interface GetBankingServicesUseCase {
    suspend operator fun invoke(): NetworkResult<List<BankingServices>>
}
