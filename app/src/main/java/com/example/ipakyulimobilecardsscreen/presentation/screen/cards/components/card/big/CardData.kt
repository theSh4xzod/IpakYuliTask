package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.big

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.presentation.style.text.PrimaryTextOfBigCard
import com.example.ipakyulimobilecardsscreen.presentation.style.text.SecondaryTextOfBigCard
import com.example.ipakyulimobilecardsscreen.utils.extension.formatCardNumberForBigItem

@Composable
fun CardData(
    pan: String,
    expire: String
) {

    val formattedPan = remember(pan) { pan.formatCardNumberForBigItem() }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(36.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Black.copy(alpha = 0.4f))
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            SecondaryTextOfBigCard(text = formattedPan)
        }

        Spacer(modifier = Modifier.weight(1f))

        SecondaryTextOfBigCard(text = expire)

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Black.copy(alpha = 0.4f))
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            PrimaryTextOfBigCard(
                text = "VISA",
                fontStyle = FontStyle.Italic
            )
        }
    }
}