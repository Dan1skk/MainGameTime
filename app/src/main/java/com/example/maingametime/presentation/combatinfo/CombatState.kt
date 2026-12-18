package com.example.maingametime.presentation.combatinfo

import com.example.networkkit.domain.model.GameInfoModel
import com.example.networkkit.domain.model.UserInfoModel

data class CombatState(
    val isLoading: Boolean = false,
    val errorMsg: String = "",
    val gameInfoModel: GameInfoModel? = null,
    val usersList: List<UserInfoModel> = emptyList(),
)
