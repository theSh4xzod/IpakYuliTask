package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.little

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.presentation.theme.PrimaryColor

@Composable
fun LittleCardItem(
    pan: String,
    balance: String,
    currency: String,
    vendor: String,
    title: String,
    coverUrl: String,
    isActive: Boolean
) {

    Box(
        modifier = Modifier
            .wrapContentSize()
            .padding(horizontal = 4.dp)
    ) {

        val cardElevation = remember(isActive) {
            if (isActive) 8.dp
            else 0.dp
        }
        val cardContainerColor = remember(isActive) {
            if (isActive) PrimaryColor
            else Color.Black.copy(alpha = 0.2f)
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = cardElevation),
            colors = CardDefaults.cardColors(containerColor = cardContainerColor)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CoverPart(
                    coverUrl = coverUrl,
                    isActive = isActive
                )

                DataPart(
                    pan = pan,
                    balance = balance,
                    currency = currency,
                    vendor = vendor,
                    title = title,
                    isActive = isActive
                )
            }
        }
    }
}
