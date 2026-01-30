package com.example.ipakyulimobilecardsscreen.data.repository

import com.example.ipakyulimobilecardsscreen.data.mapper.toDomain
import com.example.ipakyulimobilecardsscreen.data.remote.source.RemoteDataSource
import com.example.ipakyulimobilecardsscreen.domain.model.Card
import com.example.ipakyulimobilecardsscreen.domain.model.TransactionHistory
import com.example.ipakyulimobilecardsscreen.domain.repository.AccountRepository
import com.example.ipakyulimobilecardsscreen.utils.extension.toFailure
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource
): AccountRepository {

    override suspend fun getAllCards(): NetworkResult<List<Card>> {
        return try {
            val dtoList = remoteDataSource.getCards()
            val domainList = dtoList.map { it.toDomain() }
            NetworkResult.Success(domainList)
        } catch (e: Exception) {
            NetworkResult.Error(e.toFailure())
        }
    }

    override suspend fun getTransactionHistory(): NetworkResult<List<TransactionHistory>> {
        val dtoList = remoteDataSource.getTransactionHistory()
        val domainList = dtoList.map { it.toDomain() }
        return NetworkResult.Success(domainList)
    }
}