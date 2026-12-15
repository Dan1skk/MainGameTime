package com.example.maingametime.presentation.landing

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.uikit.bottombar.UiKitBottomBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun LandingScreen(
    vm: LandingVM = koinViewModel(),
    onStatisticsClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onFabClick: () -> Unit,
    onChatClick: () -> Unit,
    onProfileClick: () -> Unit,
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
        },
        topBar = {
            LandingTopBar(
                onHamburgerClick = {},
                imgRes = state.userInfoModel?.userpic ?: "",
                userName = state.userInfoModel?.userName ?: "Loading..."
            )
        }
    ) { innerPadding ->
        LandingContent(modifier = Modifier.padding(innerPadding))
    }
}