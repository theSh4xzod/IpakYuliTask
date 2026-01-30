package com.example.ipakyulimobilecardsscreen.presentation.screen.search.components.bar

import androidx.compose.foundation.clickable
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.style.items.CustomTopAppBar

@Composable
fun SearchTopBar(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {}
) {

    CustomTopAppBar(
        modifier = modifier,
        titleResId = R.string.title_search,
        navigationIcon = {
            Icon(
                painter = painterResource(R.drawable.icon_back),
                contentDescription = null,
                modifier = Modifier.clickable { onBackClick() },
                tint = Color.White
            )
        }
    )

}