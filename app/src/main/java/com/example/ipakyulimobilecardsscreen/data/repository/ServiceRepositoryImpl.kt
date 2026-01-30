package com.example.ipakyulimobilecardsscreen.data.repository

import com.example.ipakyulimobilecardsscreen.data.mapper.toDomain
import com.example.ipakyulimobilecardsscreen.data.remote.source.RemoteDataSource
import com.example.ipakyulimobilecardsscreen.domain.model.BankingServices
import com.example.ipakyulimobilecardsscreen.domain.model.Useful
import com.example.ipakyulimobilecardsscreen.domain.repository.ServiceRepository
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult
import javax.inject.Inject

class ServiceRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource
): ServiceRepository {

    override suspend fun getBankingServices(): NetworkResult<List<BankingServices>> {
        val dtoList = remoteDataSource.getBankingServices()
        val domainList = dtoList.map { it.toDomain() }
        return NetworkResult.Success(domainList)
    }

    override suspend fun getUseful(): NetworkResult<Useful> {
        val dto = remoteDataSource.getUseful()
        val domainList = dto.toDomain()
        return NetworkResult.Success(domainList)
    }

}