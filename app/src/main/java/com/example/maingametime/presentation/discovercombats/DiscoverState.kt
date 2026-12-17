package com.example.maingametime.presentation.discovercombats

import com.example.networkkit.domain.model.GameInfoModel
import com.example.networkkit.domain.model.UserInfoModel

data class DiscoverState(
    val searchQuery: String = "",

    val allGames: List<GameInfoModel> = emptyList(),
    val trendingGames: List<GameInfoModel> = emptyList(),
    val latestGames: List<GameInfoModel> = emptyList(),

    val usersList: List<UserInfoModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMsg: String = ""
)

