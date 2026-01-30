package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.little

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.presentation.style.text.AppTypography
import com.example.ipakyulimobilecardsscreen.presentation.style.text.UiTextStyle
import com.example.ipakyulimobilecardsscreen.utils.extension.getFormattedVendorResId
import com.example.ipakyulimobilecardsscreen.utils.extension.toFormattedBalance

@Composable
fun BottomData(
    balance: String,
    currency: String,
    vendor: String
) {

    val formattedBalance = remember(balance) { balance.toFormattedBalance() }
    val formattedVendorResId = remember(vendor) { vendor.getFormattedVendorResId() }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        UiTextStyle(
            text = formattedBalance,
            style = AppTypography.usualMediumTextStyle
        )
        Spacer(modifier = Modifier.width(8.dp))
        UiTextStyle(
            text = currency,
            style = AppTypography.usualMediumTextStyle,
            modifier = Modifier.weight(1f)
        )
        UiTextStyle(
            text = stringResource(formattedVendorResId),
            style = AppTypography.usualMediumTextStyle
        )
    }

}