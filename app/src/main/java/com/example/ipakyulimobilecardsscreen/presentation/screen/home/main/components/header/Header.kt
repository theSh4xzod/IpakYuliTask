package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.header

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.style.text.AppTypography
import com.example.ipakyulimobilecardsscreen.presentation.style.text.UiTextStyle

@Composable
fun Header(
    balanceStatus: String? = null,
    onHideClick: () -> Unit,
    onCardClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Transparent)
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        UiTextStyle(
            text = stringResource(id = R.string.total_balance),
            style = AppTypography.usualMediumTextStyle
        )
        Spacer(modifier = Modifier.height(12.dp))
        TotalBalance(
            balanceStatus = balanceStatus,
            onHideClick = onHideClick
        )
        Spacer(modifier = Modifier.height(16.dp))
        FinancialServices(
            onCardClick = { onCardClick() }
        )
    }
}


