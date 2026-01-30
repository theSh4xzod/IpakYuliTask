package com.example.ipakyulimobilecardsscreen.domain.usecase

import com.example.ipakyulimobilecardsscreen.domain.model.Useful
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

interface GetUsefulUseCase {
    suspend operator fun invoke(): NetworkResult<Useful>
}