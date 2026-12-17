package com.example.maingametime.presentation.landing

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import com.example.maingametime.presentation.common.CustomIndicator
import com.example.maingametime.presentation.sidemenu.SideMenuScreen
import com.example.uikit.bottombar.UiKitBottomBar
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun LandingScreen(
    vm: LandingVM = koinViewModel(),
    onLogOutNav: () -> Unit,
    onStatisticsClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onFabClick: () -> Unit,
    onChatClick: () -> Unit,
    onProfileClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onSkinChangeClick: () -> Unit,
) {
    val state by vm.state.collectAsState()
    val modalState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    LaunchedEffect(state.loggedOut) {
        if (state.loggedOut) onLogOutNav()
    }

    ModalNavigationDrawer(
        modifier = Modifier.fillMaxSize(),
        drawerContent = {
            SideMenuScreen(
                closeIcon = { scope.launch { modalState.close() } },
                imgRes = state.userInfoModel?.userpic ?: "",
                profileTitle = state.userInfoModel?.userName ?: "Loading...",
                onProfileClick = onProfileClick,
                onScheduleClick = onFabClick,
                onStatisticsClick = onStatisticsClick,
                onDiscoverClick = onDiscoverClick,
                onChatClick = onChatClick,
                onLanguageClick = onLanguageClick,
                onSkinClick = onSkinChangeClick,
                onLogOutClick = { vm.onLogOut() }
            )
        },
        drawerState = modalState,
        gesturesEnabled = true
    ) {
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
                    onHamburgerClick = { scope.launch { modalState.open() } },
                    imgRes = state.userInfoModel?.userpic ?: "",
                    userName = state.userInfoModel?.userName ?: "Loading..."
                )
            }
        ) { innerPadding ->
            LandingContent(
                modifier = Modifier.padding(innerPadding),
                onCardClick = { type ->
                    when(type) {
                        LandingCardType.DISCOVER -> onDiscoverClick()
                        LandingCardType.STATISTICS -> onStatisticsClick()
                        LandingCardType.SCHEDULE -> onFabClick()
                        LandingCardType.CHAT -> onChatClick()
                    }
                }
            )
        }
    }
}