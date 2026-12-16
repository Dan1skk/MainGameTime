package com.example.maingametime.presentation.discovercombats.card

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.uikit.UiKitColor

@Composable
fun DiscoverItem(
    title: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier) {
        Text(
            title,
            fontSize = 6.sp,
            fontFamily = PoppinsReg.fontFamily,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
//        Spacer(Modifier.height(6.dp))
        Text(
            text = content,
            fontSize = 6.sp,
            fontFamily = PoppinsBold.fontFamily,
            color = UiKitColor.redMain,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}