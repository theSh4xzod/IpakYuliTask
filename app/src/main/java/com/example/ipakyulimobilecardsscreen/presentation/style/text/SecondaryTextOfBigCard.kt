package com.example.ipakyulimobilecardsscreen.presentation.style.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SecondaryTextOfBigCard(
    text: String,
    modifier: Modifier = Modifier
) {

    Text(
        text = text,
        modifier = modifier,
        style = AppTypography.bigCardSecondaryTextStyle
    )

}