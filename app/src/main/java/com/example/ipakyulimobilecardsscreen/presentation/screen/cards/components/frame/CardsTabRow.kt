package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.frame

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.utils.constants.CardsGroupByCurrency
import com.example.ipakyulimobilecardsscreen.presentation.theme.PrimaryColor
import com.example.ipakyulimobilecardsscreen.presentation.theme.SecondaryColor
import com.example.ipakyulimobilecardsscreen.presentation.theme.TertiaryColor
import kotlinx.coroutines.launch

@Composable
fun CardsTabRow(
    pagerState: PagerState,
    tabItems: List<CardsGroupByCurrency>
) {
    val coroutineScope = rememberCoroutineScope()

    SecondaryScrollableTabRow(
        selectedTabIndex = pagerState.currentPage,
        containerColor = PrimaryColor,
        divider = { HorizontalDivider(color = Color.Transparent) },
        edgePadding = 0.dp,
        indicator = {
            TabRowDefaults.SecondaryIndicator(
                modifier = Modifier.tabIndicatorOffset(
                    selectedTabIndex = pagerState.currentPage,
                    matchContentSize = false
                ),
                color = TertiaryColor
            )
        }
    ) {
        tabItems.forEachIndexed { index, cardGroup ->
            Tab(
                selected = pagerState.currentPage == index,
                onClick = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(
                            page = index,
                            animationSpec = tween(
                                durationMillis = 350,
                                easing = FastOutSlowInEasing
                            )
                        )
                    }
                },
                text = {
                    Text(
                        text = cardGroup.value,
                        style = TextStyle(fontWeight = FontWeight.Bold)
                    )
                },
                selectedContentColor = Color.White,
                unselectedContentColor = SecondaryColor
            )
        }
    }
}