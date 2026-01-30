package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.domain.model.CardByCurrency
import com.example.ipakyulimobilecardsscreen.presentation.style.text.AppTypography
import com.example.ipakyulimobilecardsscreen.presentation.style.text.UiTextStyle
import com.example.ipakyulimobilecardsscreen.presentation.theme.PrimaryColor
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

@Composable
fun CardsOfMain(
    cardList: NetworkResult<List<CardByCurrency>>
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PrimaryColor)
            .padding(vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            UiTextStyle(
                text = stringResource(R.string.subtitle_my_cards),
                style = AppTypography.subTitleTextStyle
            )
            UiTextStyle(
                text = stringResource(R.string.all),
                style = AppTypography.utilizedTextStyle
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        when(cardList) {
            is NetworkResult.Loading -> {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is NetworkResult.Success -> {
                val cards = cardList.data

                Cards(
                    cardList = cards.find {
                        it.name == "All"
                    }?.cards ?: emptyList()
                )
            }
            is NetworkResult.Error -> {}
        }

    }

}