package com.example.ipakyulimobilecardsscreen.domain.usecase.impl

import com.example.ipakyulimobilecardsscreen.domain.repository.AccountRepository
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetTransactionHistoryUseCase
import javax.inject.Inject

class GetTransactionHistoryUseCaseImpl @Inject constructor(
    private val repository: AccountRepository
): GetTransactionHistoryUseCase {
    override suspend operator fun invoke() = repository.getTransactionHistory()
}