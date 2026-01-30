package com.example.ipakyulimobilecardsscreen.domain.usecase.impl

import com.example.ipakyulimobilecardsscreen.utils.constants.CardsGroupByCurrency
import com.example.ipakyulimobilecardsscreen.utils.constants.Currency
import com.example.ipakyulimobilecardsscreen.domain.model.Card
import com.example.ipakyulimobilecardsscreen.domain.model.CardByCurrency
import com.example.ipakyulimobilecardsscreen.domain.repository.AccountRepository
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetCardsUseCase
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult
import javax.inject.Inject

class GetCardsUseCaseImpl @Inject constructor(
    private val repository: AccountRepository
): GetCardsUseCase {

    override suspend fun invoke(): NetworkResult<List<CardByCurrency>> {
        return when (val networkResult = repository.getAllCards()) {
            is NetworkResult.Success -> {
                val groupedCards = groupCardsByCurrency(networkResult.data)
                NetworkResult.Success(groupedCards)
            }
            is NetworkResult.Error -> {
                networkResult
            }
            is NetworkResult.Loading -> {
                networkResult
            }
        }
    }

    private fun groupCardsByCurrency(cards: List<Card>): List<CardByCurrency> {
        val mappedList = mutableListOf<CardByCurrency>()
        val usdCards = mutableListOf<Card>()
        val uzsCards = mutableListOf<Card>()

        cards.forEach { card ->
            when (card.currency) {
                Currency.UZS.value -> uzsCards.add(card)
                Currency.USD.value -> usdCards.add(card)
            }
        }

        mappedList.add(
            CardByCurrency(
                name = CardsGroupByCurrency.ALL.value,
                cards = cards
            )
        )

        mappedList.add(
            CardByCurrency(
                name = CardsGroupByCurrency.UZS.value,
                cards = uzsCards
            )
        )

        mappedList.add(
            CardByCurrency(
                name = CardsGroupByCurrency.USD.value,
                cards = usdCards
            )
        )

        mappedList.add(
            CardByCurrency(
                name = CardsGroupByCurrency.WALLET.value,
                cards = emptyList()
            )
        )

        return mappedList.toList()
    }

}