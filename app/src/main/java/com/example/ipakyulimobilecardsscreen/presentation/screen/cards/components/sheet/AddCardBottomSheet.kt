package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.components.sheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.presentation.theme.PrimaryColor
import com.example.ipakyulimobilecardsscreen.presentation.theme.TextColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewCardBottomSheet(
    onDismiss: () -> Unit
) {

    ModalBottomSheet(
        onDismissRequest = { onDismiss() },
        containerColor = PrimaryColor,
        contentColor = Color.Black
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(vertical = 16.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.action_add_card),
                style = TextStyle(
                    fontSize = 16.sp,
                    color = TextColor
                )
            )
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = stringResource(R.string.action_order_card),
                style = TextStyle(
                    fontSize = 16.sp,
                    color = TextColor
                )
            )
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = stringResource(R.string.action_open_virtual_card),
                style = TextStyle(
                    fontSize = 16.sp,
                    color = TextColor
                )
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }

}