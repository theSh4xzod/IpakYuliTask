package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.frame

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.domain.error.Failure
import com.example.ipakyulimobilecardsscreen.presentation.theme.SecondaryColor

@Composable
fun FrameOfError(
    failure: Failure
) {
    val messageId = when (failure) {
        Failure.NoInternet -> R.string.error_internet_connection
        Failure.BadRequest -> R.string.error_bad_request
        Failure.Unauthorized -> R.string.error_unauthorized
        Failure.Forbidden -> R.string.error_forbidden
        Failure.NotFound -> R.string.error_not_found
        Failure.InternalServerError -> R.string.error_internal_server
        Failure.Unknown -> R.string.error_unknown
    }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(messageId),
            style = TextStyle(
                color = SecondaryColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            ), textAlign = TextAlign.Center
        )
    }

}