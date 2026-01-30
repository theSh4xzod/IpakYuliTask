package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.header

import androidx.compose.runtime.Composable
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.style.items.FinancialServicesStyle

@Composable
fun ServiceCardsAndWallet(
    onCardClick: () -> Unit = {}
) {

    FinancialServicesStyle(
        onClick = onCardClick,
        serviceNameId = R.string.title_cards_and_wallets,
        serviceIconId = R.drawable.icon_cards_and_wallet
    )

}