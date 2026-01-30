package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.card.big

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.material3.Card
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.domain.model.Card

@Composable
fun BigCardItem(
    card: Card,
    isFlipped: Boolean,
    onClick: () -> Unit
) {

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        label = "cardRotation",
        animationSpec = tween(durationMillis = 1200)
    )

    Box(
        modifier = Modifier.clickable { onClick() }
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 16 * density
                }
                .padding(horizontal = 16.dp)
        ) {
            if (rotation < 90f) {
                BigCardItemFront(card = card)
            } else {
                BigCardItemBack(
                    modifier = Modifier.graphicsLayer { rotationY = 180f }
                )
            }
        }
    }

}