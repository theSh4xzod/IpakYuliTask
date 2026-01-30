package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.little

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DataPart(
    pan: String,
    balance: String,
    currency: String,
    vendor: String,
    title: String,
    isActive: Boolean
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        TopData(
            pan = pan,
            title = title,
            isActive = isActive
        )
        Spacer(modifier = Modifier.height(16.dp))
        BottomData(
            balance = balance,
            currency = currency,
            vendor = vendor
        )
    }

}