package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.big

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.presentation.style.text.PrimaryTextOfBigCard
import com.example.ipakyulimobilecardsscreen.presentation.style.text.SecondaryTextOfBigCard
import com.example.ipakyulimobilecardsscreen.utils.extension.toFormattedBalance

@Composable
fun CardBalance(
    balance: String = "",
    currency: String = ""
) {

    val formattedBalance = remember(balance) { balance.toFormattedBalance() }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        PrimaryTextOfBigCard(
            text = formattedBalance,
            shadow = Shadow(
                color = Color.Black,
                blurRadius = 4f
            )
        )
        Spacer(modifier = Modifier.width(6.dp))
        SecondaryTextOfBigCard(text = currency)
    }
}