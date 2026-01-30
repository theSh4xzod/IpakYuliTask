package com.example.ipakyulimobilecardsscreen.domain.usecase

import com.example.ipakyulimobilecardsscreen.domain.model.CardByCurrency
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

interface GetCardsUseCase {
    suspend operator fun invoke() : NetworkResult<List<CardByCurrency>>
}