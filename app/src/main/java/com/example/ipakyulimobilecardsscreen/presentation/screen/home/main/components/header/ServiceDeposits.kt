package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.header

import androidx.compose.runtime.Composable
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.style.items.FinancialServicesStyle

@Composable
fun ServiceDeposits(
    onDepositClick: () -> Unit = {}
) {

    FinancialServicesStyle(
        onClick = onDepositClick,
        serviceNameId = R.string.title_deposits,
        serviceIconId = R.drawable.icon_deposits
    )

}