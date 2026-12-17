package com.example.maingametime.presentation.discovercombats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.maingametime.presentation.common.CustomAlertDialog
import com.example.maingametime.presentation.common.CustomIndicator
import com.example.maingametime.presentation.discovercombats.card.DiscoverGameCard
import com.example.maingametime.presentation.discovercombats.common.DiscoverBarItem
import com.example.maingametime.presentation.discovercombats.common.DiscoverPopularPlayer
import com.example.maingametime.presentation.discovercombats.topbar.DiscoverTopBar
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
    onGameClick: (Long) -> Unit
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
                DiscoverBarItem("Trending this week")
            }

            //trending games section
            items(state.trendingGames) { game ->
                val host = state.usersList.find { it.id == game.creatorId }
                val guest = state.usersList.find { it.id == game.opponentId }

                Spacer(Modifier.height(10.dp))
                DiscoverGameCard(
                    hostUserPic = host?.userpic ?: "",
                    guestUserPic = guest?.userpic ?: "",
                    hostUserName = host?.userName ?: "Loading...",
                    guestUserName = guest?.userName ?: "No opponent",
                    gameName = game.gameName,
                    gameStatus = game.status,
                    winPrice = game.winningPrice.toString(),
                    onClick = { onGameClick(game.id) }
                )

            }

            // most popular player section
            item {
                Spacer(Modifier.height(40.dp))
                DiscoverBarItem("Most Popular Players")
                Spacer(Modifier.height(20.dp))
            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.usersList.shuffled().take(2)) { player ->
                        DiscoverPopularPlayer(
                            imgRes = player.userpic,
                            playerName = player.userName
                        )
                    }
                }
            }

            // latest combat section
            item {
                Spacer(Modifier.height(34.dp))
                DiscoverBarItem("Latest Combats")
            }
            items(state.latestGames) { game ->
                val host = state.usersList.find { it.id == game.creatorId }
                val guest = state.usersList.find { it.id == game.opponentId }

                Spacer(Modifier.height(10.dp))
                DiscoverGameCard(
                    hostUserPic = host?.userpic ?: "",
                    guestUserPic = guest?.userpic ?: "",
                    hostUserName = host?.userName ?: "No opponent",
                    guestUserName = guest?.userName ?: "No opponent",
                    gameName = game.gameName,
                    gameStatus = game.status,
                    winPrice = game.winningPrice.toString(),
                    onClick = { onGameClick(game.id) }
                )
            }
        }

        if (state.isLoading) CustomIndicator()
        if (state.errorMsg.isNotBlank()) CustomAlertDialog(
            onDismissReq = { vm.errorCleaner() },
            textMsg = state.errorMsg
        )
    }
}