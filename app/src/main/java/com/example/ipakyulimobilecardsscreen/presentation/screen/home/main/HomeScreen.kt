package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.bar.HomeTopBar
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.viewmodel.HomeViewModel
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.header.Header
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.accounts.MyAccounts
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.banking.BankingServices
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.cards.CardsOfMain
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.favourites.Favourites
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.useful.Useful
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    navController: NavController
) {

    val bankingServices by viewModel.bankingServices.collectAsState()
    val useful by viewModel.useful.collectAsState()
    val cards by viewModel.cards.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()

    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.bg_home_header),
            contentDescription = "Background Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            topBar = {
                HomeTopBar(
                    modifier = Modifier.statusBarsPadding(),
                    onProfileClick = { },
                    onSearchClick = { },
                    onNotificationClick = { }
                )
            }
        ) { paddingValues ->
            PullToRefreshBox(
                modifier = Modifier.padding(paddingValues),
                isRefreshing = isRefreshing,
                onRefresh = { viewModel.onRefresh() }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                ) {
                    Header(
                        onHideClick = {},
                        onCardClick = { navController.navigate(LocalConstants.CARDS_AND_WALLETS) }
                    )

                    BankingServices(bankingServices)

                    Useful(useful)

                    Favourites()

                    MyAccounts()

                    CardsOfMain(cards)
                }
            }
        }

    }


}
