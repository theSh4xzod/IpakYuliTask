package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.bar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.style.items.AddIcon
import com.example.ipakyulimobilecardsscreen.presentation.style.items.CustomTopAppBar
import com.example.ipakyulimobilecardsscreen.presentation.theme.TertiaryColor

@Composable
fun CardsTopBar(
    sortIcon: Int = R.drawable.icon_sort_by_little,
    onSortClick: () -> Unit,
    onNewCardClick: () -> Unit,
    onBackClick: () -> Unit
) {

    CustomTopAppBar(
        navigationIcon = {
            Icon(
                modifier = Modifier.clickable { onBackClick() },
                painter = painterResource(R.drawable.icon_back),
                contentDescription = null,
                tint = Color.White
            )
        },
        titleResId = R.string.title_cards_and_wallets
    ) {
        Icon(
            painter = painterResource(sortIcon),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .size(28.dp)
                .clickable{ onSortClick() }
        )
        Spacer(modifier = Modifier.width(16.dp))

        AddIcon { onNewCardClick() }
    }

}