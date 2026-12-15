package com.example.maingametime.presentation.schedule

import com.example.networkkit.domain.model.GameInfoModel

data class ScheduleState(
    val gameName: String = "",
    val categoryGame: String = "",
    val winningPrice: String = "",

    val dateFrom: String = "",
    val timeFrom: String = "",
    val dateTo: String = "",
    val timeTo: String = "",

    val description: String = "",
    val isNotifyEnabled: Boolean = false,

    val errorMsg: String = "",
    val isGameCreated: Boolean = false,
    val isLoading: Boolean = false
)
