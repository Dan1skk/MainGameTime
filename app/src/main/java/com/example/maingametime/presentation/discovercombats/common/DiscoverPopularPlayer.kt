package com.example.maingametime.presentation.discovercombats.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.maingametime.R
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.uikit.UiKitColor

@Composable
fun DiscoverPopularPlayer(
    modifier: Modifier = Modifier,
    imgRes: String,
    playerName: String
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, color = UiKitColor.redMain, shape = RoundedCornerShape(10.dp))
            .padding(10.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            AsyncImage(
                model = imgRes.ifBlank { R.drawable.question },
                contentDescription = null,
                modifier = Modifier.clip(CircleShape).size(38.dp)
            )
            Spacer(Modifier.width(8.dp))
            Column(
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = playerName.ifBlank { "Loading..." },
                    fontFamily = PoppinsBold.fontFamily,
                    fontSize = 6.sp,
                    lineHeight = 10.sp
                )
                Spacer(Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(R.drawable.echelon), contentDescription = null)
                    Spacer(Modifier.width(2.dp))
                    Text(
                        "Gold Player",
                        fontSize = 6.sp,
                        color = Color(0xFFF4C73E),
                        fontFamily = PoppinsReg.fontFamily,
                        lineHeight = 10.sp
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Status: ",
                        fontSize = 6.sp,
                        fontFamily = PoppinsReg.fontFamily,
                        lineHeight = 10.sp
                    )
                    Text(
                        "Online",
                        fontSize = 6.sp,
                        fontFamily = PoppinsReg.fontFamily,
                        color = Color(0xFF08F403),
                        lineHeight = 10.sp
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Category’s: ",
                        fontSize = 6.sp,
                        fontFamily = PoppinsReg.fontFamily,
                        lineHeight = 10.sp
                    )
                    Text(
                        "Action, Soccer...",
                        fontSize = 6.sp,
                        fontFamily = PoppinsReg.fontFamily,
                        color = UiKitColor.redMain,
                        lineHeight = 10.sp
                    )
                }
            }
        }
        Spacer(Modifier.height(6.dp))
    }
}