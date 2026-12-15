package com.example.maingametime.presentation.sidemenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.maingametime.R
import com.example.uikit.UiKitColor


@Composable
@Preview(showBackground = true)
private fun prside() {
    SideMenuScreen(
        closeIcon = {},
        imgRes = "",
        profileTitle = "Stone Stellar",
        onProfileClick = {},
        onScheduleClick = {},
        onStatisticsClick = {},
        onDiscoverClick = {},
        onChatClick = {},
        onLanguageClick = {},
        onSkinClick = {},
        onLogOutClick = {}
    )
}

@Composable
fun SideMenuScreen(
    closeIcon: () -> Unit,
    imgRes: String,
    profileTitle: String,
    onProfileClick: () -> Unit,
    onScheduleClick: () -> Unit,
    onStatisticsClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onChatClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onSkinClick: () -> Unit,
    onLogOutClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .fillMaxSize()
            .padding(horizontal = 60.dp)
    ) {
        item {
            Spacer(Modifier.height(24.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                IconButton(onClick = closeIcon) {
                    Icon(
                        painter = painterResource(R.drawable.close_icon),
                        contentDescription = null,
                        tint = UiKitColor.redMain
                    )
                }
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                AsyncImage(
                    model = imgRes,
                    contentDescription = null,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .border(width = 4.dp, color = UiKitColor.redMain, shape = CircleShape)
                )
                Spacer(Modifier.width(12.dp))
                Column() {
                    Text(
                        text = profileTitle,
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                        color = UiKitColor.redMain,
                        fontSize = 16.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(painterResource(R.drawable.echelon), contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text(
                            "Gold Player",
                            fontSize = 10.sp,
                            color = Color(0xFFF4C73E),
                            fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg))
                        )
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(52.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(34.dp)
            ) {
                SideMenuElement(
                    imgRes = R.drawable.profile_icon,
                    title = "My Profile",
                    onClick = onProfileClick
                )
                SideMenuElement(
                    imgRes = R.drawable.schedule_icon,
                    title = "Schedule",
                    onClick = onScheduleClick
                )
                SideMenuElement(
                    imgRes = R.drawable.statistics_icon,
                    title = "Statistics",
                    onClick = onStatisticsClick
                )
                SideMenuElement(
                    imgRes = R.drawable.location_pin,
                    title = "Discover Combat",
                    onClick = onDiscoverClick
                )
                SideMenuElement(
                    imgRes = R.drawable.chat,
                    title = "Chat",
                    onClick = onChatClick
                )
                SideMenuElement(
                    imgRes = R.drawable.change_language_icon,
                    title = "Change Language",
                    onClick = onLanguageClick
                )
                SideMenuElement(
                    imgRes = R.drawable.change_skin,
                    title = "Change App Skin",
                    onClick = onSkinClick
                )
            }
        }
        item {
            Spacer(Modifier.height(102.dp))
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
                SideMenuElement(
                    imgRes = R.drawable.logout_icon,
                    title = "Logout",
                    onClick = onLogOutClick
                )
            }
        }
    }
}