package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.cards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.domain.model.Card
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.little.LittleCardItem

@Composable
fun Cards(
    cardList: List<Card>
) {

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(0.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 24.dp)
    ) {
        items(
            count = cardList.size,
            key = { cardList[it].id }
        ) {
            LittleCardItem(
                pan = cardList[it].pan,
                balance = cardList[it].balance,
                title = cardList[it].title,
                vendor = cardList[it].vendor,
                currency = cardList[it].currency,
                coverUrl = cardList[it].cover.coverMini,
                isActive = cardList[it].isActive
            )
        }
    }

}