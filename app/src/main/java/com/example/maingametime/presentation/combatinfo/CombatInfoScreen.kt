package com.example.maingametime.presentation.combatinfo

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.common.CustomAlertDialog
import com.example.maingametime.presentation.common.CustomIndicator
import com.example.maingametime.presentation.common.PoppinsBold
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
        }

        if (state.isLoading) CustomIndicator()
        if (state.errorMsg.isNotBlank()) CustomAlertDialog(
            onDismissReq = vm::errorCleaner,
            textMsg = state.errorMsg
        )
    }
}