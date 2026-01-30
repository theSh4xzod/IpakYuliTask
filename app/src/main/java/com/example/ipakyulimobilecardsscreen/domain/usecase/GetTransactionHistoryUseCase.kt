package com.example.ipakyulimobilecardsscreen.domain.usecase

import com.example.ipakyulimobilecardsscreen.domain.model.TransactionHistory
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

interface GetTransactionHistoryUseCase {
    suspend operator fun invoke(): NetworkResult<List<TransactionHistory>>
}