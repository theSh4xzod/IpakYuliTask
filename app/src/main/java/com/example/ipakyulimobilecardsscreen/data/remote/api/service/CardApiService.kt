package com.example.ipakyulimobilecardsscreen.data.remote.api.service

import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.BankingServicesDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.CardDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.TransactionHistoryDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.UsefulDto
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.BANKING_SERVICES
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.CARDS
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.TRANSACTION_HISTORY
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.USEFUL
import retrofit2.http.GET

interface CardApiService {
    @GET(CARDS)
    suspend fun getCards(): List<CardDto>

    @GET(BANKING_SERVICES)
    suspend fun getBankingServices(): List<BankingServicesDto>

    @GET(USEFUL)
    suspend fun getUseful(): UsefulDto

    @GET(TRANSACTION_HISTORY)
    suspend fun getTransactionHistory(): List<TransactionHistoryDto>
}
