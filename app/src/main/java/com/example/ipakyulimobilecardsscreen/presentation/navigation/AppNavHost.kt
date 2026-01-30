package com.example.ipakyulimobilecardsscreen.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ipakyulimobilecardsscreen.presentation.screen.cards.CardsScreen
import com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.HomeScreen
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants

@Composable
fun AppNavHost() {

    val startDestination: String = LocalConstants.MAIN
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(startDestination) {
            HomeScreen(navController = navController)
        }

        composable(LocalConstants.CARDS_AND_WALLETS) {
            CardsScreen(navController = navController)
        }

    }

}