package com.example.ipakyulimobilecardsscreen.presentation.screen.cards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.bar.CardsTopBar
import com.example.ipakyulimobilecardsscreen.utils.constants.CardsGroupByCurrency
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.frame.CardsTabRow
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.frame.FrameOfError
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.frame.ListOfCards
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.sheet.NewCardBottomSheet
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.viewmodel.CardViewModel
import com.example.ipakyulimobilecardsscreen.presentation.theme.PrimaryColor
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult

@Composable
fun CardsScreen(
    viewModel: CardViewModel = hiltViewModel(),
    navController: NavController
) {
    val cardsResult by viewModel.cards.collectAsState()
    val cardFlippedState by viewModel.cardFlippedState.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    val sortType by viewModel.sortType.collectAsState()
    val sortIcon by viewModel.sortIconRes.collectAsState()

    val tabItems = remember { CardsGroupByCurrency.entries }
    val pagerState = rememberPagerState { tabItems.size }

    val showBottomSheet = remember { mutableStateOf(false) }

    if (showBottomSheet.value) {
        NewCardBottomSheet(onDismiss = { showBottomSheet.value = false })
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = PrimaryColor,
        topBar = {
            Column(modifier = Modifier.statusBarsPadding()) {
                CardsTopBar(
                    sortIcon = sortIcon,
                    onSortClick = { viewModel.onSortToggled() },
                    onNewCardClick = { showBottomSheet.value = true },
                    onBackClick = { navController.popBackStack() }
                )
                CardsTabRow(pagerState = pagerState, tabItems = tabItems)
            }
        }
    ) { innerPadding ->

        PullToRefreshBox(
            modifier = Modifier.padding(innerPadding),
            isRefreshing = isRefreshing,
            onRefresh = { viewModel.onRefresh() }
        ) {
            when (val currentResult = cardsResult) {
                is NetworkResult.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is NetworkResult.Success -> {
                    val cardGroups = currentResult.data
                    HorizontalPager(
                        state = pagerState,
                        key = { page -> tabItems[page].value },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 8.dp)
                    ) { page ->
                        val cardsForPage = cardGroups.find {
                            it.name == tabItems[page].value
                        }?.cards ?: emptyList()

                        ListOfCards(
                            cards = cardsForPage,
                            sortType = sortType,
                            cardFlippedState = cardFlippedState,
                            onCardClick = { cardId -> viewModel.onCardFlipped(cardId = cardId) }
                        )
                    }
                }

                is NetworkResult.Error -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        item {
                            FrameOfError(currentResult.failure)
                        }
                    }
                }
            }
        }
    }
}
