package com.example.ipakyulimobilecardsscreen.data.remote.source

import com.example.ipakyulimobilecardsscreen.data.remote.api.service.CardApiService
import javax.inject.Inject

class RemoteDataSourceImpl @Inject constructor(
    private val api: CardApiService
): RemoteDataSource {
    override suspend fun getCards() = api.getCards()

    override suspend fun getBankingServices() = api.getBankingServices()

    override suspend fun getUseful() = api.getUseful()

    override suspend fun getTransactionHistory() = api.getTransactionHistory()
}