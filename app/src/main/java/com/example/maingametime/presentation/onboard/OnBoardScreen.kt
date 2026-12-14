package com.example.maingametime.presentation.onboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.uikit.UiKitPagination

@Composable
fun OnBoardScreen(
    pageCount: List<OnBoardingPage>,
    onNavigate: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { pageCount.size })

    Scaffold() { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
            ) { page ->
                OnBoardContent(
                    page = pageCount[page],
                    isLastPage = page == pageCount.lastIndex,
                    onNext = onNavigate
                )
            }
            UiKitPagination(
                pageCount = pageCount.size,
                currentPage = pagerState.currentPage,
            )
        }
    }
}