package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.useful

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.domain.model.Useful
import com.example.ipakyulimobilecardsscreen.presentation.style.text.AppTypography
import com.example.ipakyulimobilecardsscreen.presentation.style.text.UiTextStyle
import com.example.ipakyulimobilecardsscreen.presentation.theme.PrimaryColor
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

@Composable
fun Useful(
    useful: NetworkResult<Useful>,
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PrimaryColor)
            .padding(vertical = 16.dp)
    ) {
        UiTextStyle(
            text = stringResource(R.string.subtitle_useful),
            style = AppTypography.subTitleTextStyle,
            modifier = Modifier.fillMaxWidth().padding(start = 32.dp)
        )
        Spacer(modifier = Modifier.padding(12.dp))

        when(useful) {
            is NetworkResult.Loading -> {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is NetworkResult.Success -> {
                UsefulContent(useful.data.data)
            }
            is NetworkResult.Error -> {  }
        }
    }

}