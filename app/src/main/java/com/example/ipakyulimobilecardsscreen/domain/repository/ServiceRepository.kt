package com.example.ipakyulimobilecardsscreen.domain.repository

import com.example.ipakyulimobilecardsscreen.domain.model.BankingServices
import com.example.ipakyulimobilecardsscreen.domain.model.Useful
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

interface ServiceRepository {

    suspend fun getBankingServices(): NetworkResult<List<BankingServices>>

    suspend fun getUseful(): NetworkResult<Useful>

}