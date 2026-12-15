package com.example.maingametime.presentation.landing

import com.example.networkkit.domain.model.UserInfoModel

data class LandingState(
    val userInfoModel: UserInfoModel? = null,
    val loggedOut: Boolean = false,
    val isLoading: Boolean = false
)
