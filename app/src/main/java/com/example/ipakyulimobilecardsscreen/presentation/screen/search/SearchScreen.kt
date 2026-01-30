package com.example.ipakyulimobilecardsscreen.presentation.screen.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.ipakyulimobilecardsscreen.presentation.screen.search.components.bar.SearchTopBar
import com.example.ipakyulimobilecardsscreen.presentation.theme.PrimaryColor

@Composable
fun SearchScreen() {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            SearchTopBar(
                modifier = Modifier.statusBarsPadding(),
                onBackClick = { }
            )
        },
        containerColor = PrimaryColor
    ) {
        Box(
            modifier = Modifier.padding(it)
        )
    }

}