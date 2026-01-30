package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.header

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun FinancialServices(
    onCardClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Top
    ) {
        ServiceCardsAndWallet(
            onCardClick = { onCardClick() }
        )
        ServiceLoans()
        ServiceDeposits()
    }

}