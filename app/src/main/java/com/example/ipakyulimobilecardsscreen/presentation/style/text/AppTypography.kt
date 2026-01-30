package com.example.ipakyulimobilecardsscreen.presentation.style.text

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.ipakyulimobilecardsscreen.presentation.theme.SecondaryColor
import com.example.ipakyulimobilecardsscreen.presentation.theme.TertiaryColor
import com.example.ipakyulimobilecardsscreen.presentation.theme.TextColor

object AppTypography {
    val littleCardTopTextStyle = TextStyle(fontSize = 14.sp, color = SecondaryColor)
    val littleCardTopTextErrorStyle = TextStyle(fontSize = 14.sp, color = Color.Red)

    val usualSmallTextStyle = TextStyle(fontSize = 12.sp, color = TextColor, fontWeight = FontWeight.Medium)
    val usualMediumTextStyle = TextStyle(fontSize = 16.sp, color = TextColor)

    val balanceTextStyle = TextStyle(fontSize = 18.sp, color = TextColor, fontWeight = FontWeight.Medium)

    val subTitleTextStyle = TextStyle(fontSize = 18.sp, color = SecondaryColor, fontWeight = FontWeight.Medium)
    val utilizedTextStyle = TextStyle(fontSize = 14.sp, color = TertiaryColor, fontWeight = FontWeight.Medium)

    val bigCardPrimaryTextStyle = TextStyle(
        color = TextColor,
        fontSize = 24.sp,
        fontWeight = FontWeight.ExtraBold,
    )
    val bigCardSecondaryTextStyle = TextStyle(
        color = TextColor,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        shadow = Shadow(color = Color.Black, blurRadius = 4f)
    )
}
