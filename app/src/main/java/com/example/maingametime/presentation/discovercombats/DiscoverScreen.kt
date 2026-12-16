package com.example.maingametime.presentation.discovercombats

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.common.CustomAlertDialog
import com.example.maingametime.presentation.common.CustomIndicator
import com.example.maingametime.presentation.common.PoppinsBold
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.maingametime.presentation.discovercombats.card.DiscoverGameCard
import com.example.maingametime.presentation.discovercombats.topbar.DiscoverTopBar
import com.example.uikit.UiKitColor
import com.example.uikit.bottombar.UiKitBottomBar
import org.koin.androidx.compose.koinViewModel


@Composable
fun DiscoverScreen(
    vm: DiscoverVM = koinViewModel(),
    onBackClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onChatClick: () -> Unit,
    onFabClick: () -> Unit,
    onProfileClick: () -> Unit,
    onStatisticsClick: () -> Unit,
) {
    val state by vm.state.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            UiKitBottomBar(
                statisticsClick = onStatisticsClick,
                discoverClick = onDiscoverClick,
                fabClick = onFabClick,
                chatClick = onChatClick,
                profileClick = onProfileClick
            )
        }
    ) { innerPadding ->

        if (state.isLoading) CustomIndicator()
        if (state.errorMsg.isNotBlank()) CustomAlertDialog(
            onDismissReq = { vm.errorCleaner() },
            textMsg = state.errorMsg
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            item {
                DiscoverTopBar(
                    backClick = onBackClick,
                    searchState = "",
                    onSearchChange = {}
                )
            }
            item {
                Spacer(Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Trending this week",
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
            items(state.trendingGames) { game ->

                val host = state.usersList.find { it.id == game.creatorId }
                val guest = state.usersList.find { it.id == game.opponentId }

                Spacer(Modifier.height(20.dp))
                DiscoverGameCard(
                    hostUserPic = host?.userpic ?: "",
                    guestUserPic = guest?.userpic ?: "",
                    hostUserName = host?.userName ?: "Loading...",
                    guestUserName = guest?.userName ?: "No opponent",
                    gameName = game.gameName,
                    gameStatus = game.status,
                    winPrice = game.winningPrice.toString(),
                )

            }
        }
    }
}