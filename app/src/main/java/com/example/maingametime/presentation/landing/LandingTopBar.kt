package com.example.maingametime.presentation.landing

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.maingametime.R
import com.example.uikit.UiKitColor

@Composable
fun LandingTopBar(
    modifier: Modifier = Modifier,
    onHamburgerClick: () -> Unit,
    imgRes: String,
    userName: String
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onHamburgerClick) {
            Icon(
                painter = painterResource(R.drawable.hamburger), contentDescription = null,
                tint = UiKitColor.redMain
            )
        }
        Spacer(Modifier.weight(1f))
        AsyncImage(
            model = imgRes,
            contentDescription = null,
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .border(width = 2.dp, color = UiKitColor.redMain, shape = CircleShape)
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text = userName,
            fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
            fontSize = 12.sp
        )
    }
}