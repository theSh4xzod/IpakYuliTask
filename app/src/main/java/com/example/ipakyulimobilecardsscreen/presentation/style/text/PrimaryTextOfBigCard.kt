package com.example.ipakyulimobilecardsscreen.presentation.style.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.font.FontStyle

@Composable
fun PrimaryTextOfBigCard(
    text: String,
    fontStyle: FontStyle = FontStyle.Normal,
    shadow: Shadow = Shadow()
) {

    Text(
        text = text,
        style = AppTypography.bigCardPrimaryTextStyle.copy(
            fontStyle = fontStyle,
            shadow = shadow
        )
    )

}