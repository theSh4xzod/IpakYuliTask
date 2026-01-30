package com.example.ipakyulimobilecardsscreen.domain.usecase.impl

import com.example.ipakyulimobilecardsscreen.domain.repository.ServiceRepository
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetUsefulUseCase
import javax.inject.Inject

class GetUsefulUseCaseImpl @Inject constructor(
    private val repository: ServiceRepository
): GetUsefulUseCase {
    override suspend fun invoke() = repository.getUseful()
}