package com.example.ipakyulimobilecardsscreen.domain.repository

import com.example.ipakyulimobilecardsscreen.domain.model.Card
import com.example.ipakyulimobilecardsscreen.domain.model.TransactionHistory
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

interface AccountRepository {
    suspend fun getAllCards(): NetworkResult<List<Card>>

    suspend fun getTransactionHistory(): NetworkResult<List<TransactionHistory>>

}