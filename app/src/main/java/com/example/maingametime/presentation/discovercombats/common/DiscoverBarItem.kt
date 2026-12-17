package com.example.maingametime.presentation.discovercombats.common

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.uikit.UiKitColor

@Composable
fun DiscoverBarItem(
    title: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontFamily = PoppinsBold.fontFamily,
            color = UiKitColor.redMain,
            fontSize = 12.sp
        )
        Spacer(Modifier.weight(1f))
        Text(
            text = "View All",
            fontFamily = PoppinsReg.fontFamily,
            fontSize = 8.sp,
        )
        Spacer(Modifier.width(4.dp))
        Icon(
            painter = painterResource(R.drawable.access_icon),
            contentDescription = null,
            tint = UiKitColor.redMain
        )
    }
}