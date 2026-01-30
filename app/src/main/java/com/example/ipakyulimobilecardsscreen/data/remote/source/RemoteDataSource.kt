package com.example.ipakyulimobilecardsscreen.data.remote.source

import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.BankingServicesDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.CardDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.TransactionHistoryDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.UsefulDto

interface RemoteDataSource {
    suspend fun getCards(): List<CardDto>

    suspend fun getBankingServices(): List<BankingServicesDto>

    suspend fun getUseful(): UsefulDto

    suspend fun getTransactionHistory(): List<TransactionHistoryDto>
}