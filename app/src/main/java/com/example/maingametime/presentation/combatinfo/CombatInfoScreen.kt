package com.example.maingametime.presentation.combatinfo

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.combatinfo.common.CombatDateBanner
import com.example.maingametime.presentation.combatinfo.common.CombatItem
import com.example.maingametime.presentation.common.CustomAlertDialog
import com.example.maingametime.presentation.common.CustomIndicator
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitCheckBox
import com.example.uikit.UiKitColor
import org.koin.androidx.compose.koinViewModel

@Composable
fun CombatInfoScreen(
    vm: CombatVM = koinViewModel(),
    onBackClick: () -> Unit
) {
    val state by vm.state.collectAsState()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 40.dp)
        ) {
            item {
                Spacer(Modifier.height(16.dp))
                IconButton(onClick = onBackClick) {
                    Icon(
                        painterResource(R.drawable.back_icon),
                        contentDescription = null,
                        tint = UiKitColor.redMain
                    )
                }
                Spacer(Modifier.height(36.dp))
            }

            item {
                Text(
                    "Combat\nInformation",
                    color = UiKitColor.redMain,
                    fontFamily = PoppinsBold.fontFamily,
                    fontSize = 22.sp
                )
                Spacer(Modifier.height(16.dp))
            }
            item {
                val host = state.usersList.find { it.id == state.gameInfoModel?.creatorId }
                val guest = state.usersList.find { it.id == state.gameInfoModel?.opponentId }

                CombatItem(
                    gameName = state.gameInfoModel?.gameName ?: "Loading...",
                    gameStatus = state.gameInfoModel?.status ?: "Loading...",
                    winPrice = state.gameInfoModel?.winningPrice.toString(),
                    hostName = host?.userName ?: "Loading...",
                    hostUserPic = host?.userpic ?: "",
                    guestName = guest?.userName ?: "No opponent",
                    guestUsrPic = guest?.userpic ?: ""
                )
            }
            item {
                Spacer(Modifier.height(26.dp))
                Text(
                    "DESCRIPTION",
                    fontFamily = PoppinsBold.fontFamily,
                    fontSize = 6.sp,
                    color = UiKitColor.redMain
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = state.gameInfoModel?.gameDescription ?: "Loading...",
                    fontSize = 10.sp,
                    fontFamily = PoppinsReg.fontFamily,
                )
            }
            item {
                Spacer(Modifier.height(22.dp))
                Text(
                    "CATEGORY",
                    color = UiKitColor.redMain,
                    fontFamily = PoppinsBold.fontFamily,
                    fontSize = 6.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = state.gameInfoModel?.gameCategory ?: "Loading...",
                    fontSize = 10.sp,
                    fontFamily = PoppinsReg.fontFamily
                )
            }

            // date section
            item {
                val dateFromParts = remember(state.gameInfoModel?.gameDateFrom) {
                    state.gameInfoModel?.gameDateFrom?.split(" ") ?: emptyList()
                }
                val dateToParts = remember(state.gameInfoModel?.gameDateTo) {
                    state.gameInfoModel?.gameDateTo?.split(" ") ?: emptyList()
                }

                val dateFromText = dateFromParts.getOrNull(0) ?: "Loading..."
                val timeFromText = dateFromParts.getOrNull(1) ?: "Loading..."
                val dateToText = dateToParts.getOrNull(0) ?: "Loading..."
                val timeToText = dateToParts.getOrNull(1) ?: "Loading..."

                Spacer(Modifier.height(30.dp))
                CombatDateBanner(
                    dateFrom =dateFromText,
                    timeFrom = timeFromText,
                    dateTo = dateToText,
                    timeTo = timeToText
                )
            }

            // reminders section
            item {
                Spacer(Modifier.height(45.dp))
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    UiKitButton(
                        onClick = {},
                        name = "Join Combat!",
                        enabledState = state.gameInfoModel?.status == "waiting"
                    )
                }
                Spacer(Modifier.height(40.dp))
            }
        }

        if (state.isLoading) CustomIndicator()
        if (state.errorMsg.isNotBlank()) CustomAlertDialog(
            onDismissReq = vm::errorCleaner,
            textMsg = state.errorMsg
        )
    }
}