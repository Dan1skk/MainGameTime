package com.example.maingametime.presentation.combatinfo

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.maingametime.presentation.discovercombats.card.DiscoverPlayerBadge
import com.example.uikit.UiKitColor

@Composable
fun CombatItem(
    modifier: Modifier = Modifier,
    gameName: String,
    gameStatus: String,
    winPrice: String,
    hostName: String,
    hostUserPic: String,
    guestName: String,
    guestUsrPic: String
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .border(width = 1.dp, color = UiKitColor.redMain, shape = RoundedCornerShape(10.dp))
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column() {
                Text(
                    text = gameName,
                    fontSize = 12.sp,
                    fontFamily = PoppinsBold.fontFamily
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Status: ", fontSize = 6.sp, fontFamily = PoppinsReg.fontFamily)
                    Text(
                        text = gameStatus,
                        fontSize = 6.sp,
                        fontFamily = PoppinsBold.fontFamily,
                        color = UiKitColor.redMain
                    )
                }
            }
            Text(
                text = "$${winPrice}",
                fontFamily = PoppinsBold.fontFamily,
                color = UiKitColor.redMain,
                fontSize = 12.sp
            )
        }

        Spacer(Modifier.height(26.dp))

        // player vs player section
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            DiscoverPlayerBadge(
                imgRes = hostUserPic,
                playerName = hostName,
                imdModifier = Modifier.size(42.dp),
                fontSize = 8
            )
            Text(
                "VS",
                color = UiKitColor.redMain,
                fontFamily = PoppinsBold.fontFamily,
                fontSize = 17.sp
            )
            DiscoverPlayerBadge(
                imgRes = guestUsrPic,
                playerName = guestName,
                imdModifier = Modifier.size(42.dp),
                fontSize = 8
            )
        }
    }
}