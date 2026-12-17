package com.example.maingametime.presentation.discovercombats.topbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.uikit.UiKitColor

@Composable
fun DiscoverTopBar(
    backClick: () -> Unit,
    searchState: String,
    onSearchChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(UiKitColor.redGradientMain)
            .padding(horizontal = 30.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        IconButton(
            onClick = backClick, modifier = Modifier
//                .statusBarsPadding()
        ) {
            Icon(
                painter = painterResource(R.drawable.back_icon),
                contentDescription = null,
                tint = Color.White
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 26.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Discover\nCombats",
                fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                fontSize = 22.sp,
                color = Color.White
            )
            Text(
                text = "FILTER",
                fontSize = 12.sp,
                fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                color = Color.White
            )
        }
        Spacer(Modifier.height(20.dp))
        DiscoverSearch(
            textFieldValue = searchState,
            textFieldChange = onSearchChange
        )
        Spacer(Modifier.height(28.dp))
    }
}