package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.banking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.domain.model.BankingServices

@Composable
fun Services(
    serviceList: List<BankingServices>
) {

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(0.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 24.dp)
    ) {
        items(
            count = serviceList.size,
            key = { serviceList[it].id }
        ) {
            ServiceItem(
                serviceTitle = serviceList[it].title
            )
        }
    }

}
