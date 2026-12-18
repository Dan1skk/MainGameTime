package com.example.maingametime.presentation.combatinfo.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.uikit.UiKitColor

@Composable
fun CombatDateBanner(
    modifier: Modifier = Modifier,
    dateFrom: String,
    timeFrom: String,
    dateTo: String,
    timeTo: String
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(UiKitColor.redGradientMain, shape = RoundedCornerShape(10.dp))
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.time_icon),
                contentDescription = null,
                tint = Color.White
            )
            Text(
                text = "TIME INTERVAL",
                color = Color.White,
                fontFamily = PoppinsBold.fontFamily,
                fontSize = 10.sp
            )
        }
        Spacer(Modifier.height(14.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DateItem(
                title = "FROM",
                descrption = dateFrom
            )
            DateItem(
                title = "FROM",
                descrption = timeFrom
            )
        }
        Spacer(Modifier.height(22.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DateItem(
                title = "TO",
                descrption = dateTo
            )
            DateItem(
                title = "TO",
                descrption = timeTo
            )
        }
    }
}

@Composable
private fun DateItem(
    title: String, descrption: String
) {
    Column(horizontalAlignment = Alignment.Start) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 6.sp,
            fontFamily = PoppinsBold.fontFamily
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = descrption,
            fontFamily = PoppinsReg.fontFamily,
            color = Color.White,
            fontSize = 10.sp
        )
    }
}