package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.frame

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.BY_BIG_ITEM
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.BY_LITTLE_ITEM
import com.example.ipakyulimobilecardsscreen.domain.model.Card
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.big.BigCardItem
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.little.LittleCardItem

@Composable
fun ListOfCards(
    cards: List<Card>,
    sortType: Int = BY_BIG_ITEM,
    cardFlippedState: Map<String, Boolean>,
    onCardClick: (String) -> Unit
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(
            items = cards,
            key = { card -> card.id }
        ) { card ->

            val isFlipped = cardFlippedState[card.id] ?: false

            when(sortType) {
                BY_BIG_ITEM -> {
                    BigCardItem(
                        card = card,
                        isFlipped = isFlipped,
                        onClick = { onCardClick(card.id) }
                    )
                }
                BY_LITTLE_ITEM -> {
                    LittleCardItem(
                        pan = card.pan,
                        balance = card.balance,
                        title = card.title,
                        vendor = card.vendor,
                        currency = card.currency,
                        coverUrl = card.cover.coverMini,
                        isActive = card.isActive
                    )
                }
            }
        }
    }

}