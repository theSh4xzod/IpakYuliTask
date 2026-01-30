package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.services.useful

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ipakyulimobilecardsscreen.domain.model.UsefulData

@Composable
fun UsefulContent(
    useful: List<UsefulData>
) {

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(0.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 24.dp)
    ) {
        items(
            count = useful.size,
            key = { useful[it].id }
        ) {
            AsyncImage(
                modifier = Modifier
                    .height(68.dp)
                    .clip(RoundedCornerShape(12.dp)),
                model = useful[it].image,
                contentDescription = null
            )
        }
    }

}