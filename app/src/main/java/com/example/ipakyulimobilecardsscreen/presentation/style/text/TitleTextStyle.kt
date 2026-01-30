package com.example.ipakyulimobilecardsscreen.presentation.style.text

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

@Composable
fun TitleTextStyle(
    titleResId: Int? = null,
    emptyTitle: String = ""
) {

    Text(
        text = titleResId?.let { stringResource(id = it) } ?: emptyTitle,
        style = TextStyle(
            fontSize = 18.sp,
            color = Color.White
        )
    )

}