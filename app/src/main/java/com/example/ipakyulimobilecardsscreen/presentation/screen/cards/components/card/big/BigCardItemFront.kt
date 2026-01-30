package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.big

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ipakyulimobilecardsscreen.domain.model.Card
import com.example.ipakyulimobilecardsscreen.presentation.style.text.SecondaryTextOfBigCard

@Composable
fun BigCardItemFront(
    card: Card
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
    ) {
        AsyncImage(
            model = card.cover.cover,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.2f)
                .background(Color.Black)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Bottom
        ) {
            AsyncImage(
                model = card.cover.logoImage,
                contentDescription = null,
                modifier = Modifier
                    .height(36.dp)
                    .wrapContentWidth(),
            )

            Spacer(modifier = Modifier.weight(1f))

            CardBalance(
                card.balance,
                card.currency
            )

            Spacer(modifier = Modifier.weight(1f))

            SecondaryTextOfBigCard(
                text = card.title, modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.weight(0.5f))

            CardData(
                card.pan,
                card.expire
            )
        }

        if (!card.isActive) BlockedCardMask()

    }

}
