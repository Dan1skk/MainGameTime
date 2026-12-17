package com.example.maingametime.presentation.discovercombats.card

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.maingametime.R
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.uikit.UiKitColor

@Composable
fun DiscoverPlayerBadge(
    imgRes: String,
    playerName: String,
    imdModifier: Modifier = Modifier,
    fontSize: Int = 6
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AsyncImage(
            model = imgRes.ifBlank { R.drawable.question },
            contentDescription = null,
            modifier = imdModifier
                .clip(CircleShape)
                .size(26.dp)

        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = playerName,
            fontSize = fontSize.sp,
            fontFamily = PoppinsBold.fontFamily
        )
    }

}