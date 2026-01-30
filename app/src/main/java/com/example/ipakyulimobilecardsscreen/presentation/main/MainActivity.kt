package com.example.ipakyulimobilecardsscreen.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ipakyulimobilecardsscreen.presentation.navigation.AppNavHost
import com.example.ipakyulimobilecardsscreen.presentation.theme.IpakYuliMobileCardsScreenTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IpakYuliMobileCardsScreenTheme {
                AppNavHost()
            }
        }
    }

}
