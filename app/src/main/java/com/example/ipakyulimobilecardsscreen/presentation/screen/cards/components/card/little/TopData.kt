package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.little

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.style.text.AppTypography
import com.example.ipakyulimobilecardsscreen.presentation.style.text.UiTextStyle
import com.example.ipakyulimobilecardsscreen.utils.extension.formatCardNumberForLittleItem

@Composable
fun TopData(
    pan: String,
    title: String,
    isActive: Boolean
) {

    val formattedPan = remember(pan) { pan.formatCardNumberForLittleItem() }
    val topTextStyle = remember(isActive) {
        if (isActive) AppTypography.littleCardTopTextStyle
        else AppTypography.littleCardTopTextErrorStyle
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        UiTextStyle(
            text = if (isActive) title else stringResource(R.string.card_is_blocked),
            style = topTextStyle,
            modifier = Modifier.weight(1f)
        )
        UiTextStyle(
            text = formattedPan,
            style = AppTypography.littleCardTopTextStyle
        )
    }
}