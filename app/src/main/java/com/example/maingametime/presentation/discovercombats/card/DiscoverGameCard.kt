package com.example.maingametime.presentation.discovercombats.card

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.uikit.UiKitColor



@Composable
fun DiscoverGameCard(
    hostUserPic: String,
    guestUserPic: String,
    hostUserName: String,
    guestUserName: String,
    gameName: String,
    gameStatus: String,
    winPrice: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 30.dp)
            .clip(shape = RoundedCornerShape(10.dp))
            .border(width = 1.dp, color = UiKitColor.redMain, shape = RoundedCornerShape(10.dp))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
            DiscoverPlayerBadge(
                imgRes = hostUserPic,
                playerName = hostUserName
            )
            Text(
                "VS",
                fontFamily = PoppinsBold.fontFamily,
                fontSize = 20.sp,
                color = UiKitColor.redMain,
                modifier = Modifier.padding(horizontal = 10.dp)
            )
            DiscoverPlayerBadge(
                imgRes = guestUserPic,
                playerName = guestUserName
            )
            Spacer(Modifier.width(16.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.weight(1f)
            ) {
                DiscoverItem(
                    title = "Game Name:",
                    content = gameName,
                    modifier = Modifier.weight(1f)
                )
                DiscoverItem(
                    title = "Status:",
                    content = gameStatus,
                    modifier = Modifier.weight(1f)
                )
                DiscoverItem(
                    title = "Winning Price:",
                    content = "$${winPrice}",
                    modifier = Modifier.weight(1f)
                )
            }
        }

}