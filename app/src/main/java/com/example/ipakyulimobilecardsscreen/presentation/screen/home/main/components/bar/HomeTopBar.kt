package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.components.bar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.style.items.CustomTopAppBar
import com.example.ipakyulimobilecardsscreen.presentation.style.text.TitleTextStyle

@Composable
fun HomeTopBar(
    modifier: Modifier = Modifier,
    onProfileClick: () -> Unit,
    onSearchClick: () -> Unit,
    onNotificationClick: () -> Unit
) {

    CustomTopAppBar(
        modifier = modifier,
        backgroundColor = Color.Transparent,
        navigationIcon = {
            Icon(
                modifier = Modifier
                    .size(28.dp)
                    .clickable { onProfileClick() },
                painter = painterResource(R.drawable.icon_user),
                contentDescription = null,
                tint = Color.White
            )
        }
    ) {
        Row(
            modifier = Modifier
                .height(42.dp)
                .weight(1f)
                .clip(RoundedCornerShape(48.dp))
                .background(Color.White.copy(alpha = 0.2f))
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TitleTextStyle(titleResId = R.string.title_search)
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                painter = painterResource(R.drawable.icon_search),
                contentDescription = null,
                modifier = Modifier.clickable { onSearchClick() },
                tint = Color.White
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Icon(
            modifier = Modifier
                .size(28.dp)
                .clickable { onNotificationClick() },
            painter = painterResource(R.drawable.icon_notification),
            contentDescription = null,
            tint = Color.White
        )
    }

}