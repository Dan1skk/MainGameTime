package com.example.maingametime.presentation.combatinfo

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.maingametime.CombatInfo
import com.example.maingametime.domain.usecase.GetAllUsersUseCase
import com.example.maingametime.domain.usecase.GetGameByIdUseCase
import com.example.networkkit.domain.model.GameInfoModel
import com.example.networkkit.domain.model.UserInfoModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CombatVM(
    savedStateHandle: SavedStateHandle,
    private val getGameByIdUseCase: GetGameByIdUseCase,
    private val getAllUsersUseCase: GetAllUsersUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(CombatState())
    val state: StateFlow<CombatState> = _state.asStateFlow()

    private val tag = "CombatVM"
    private val gameId: Long = savedStateHandle.toRoute<CombatInfo>().gameID

    init {
        loadGame(gameId = gameId)
    }

    fun loadGame(gameId: Long) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val result = getGameByIdUseCase(gameId = gameId)
                val users = getAllUsersUseCase()
                _state.update {
                    it.copy(
                        gameInfoModel = GameInfoModel(
                            id = result.id,
                            createdAt = result.createdAt,
                            creatorId = result.creatorId,
                            opponentId = result.opponentId,
                            winnerId = result.winnerId,
                            status = result.status,
                            gameName = result.gameName,
                            gameCategory = result.gameCategory,
                            winningPrice = result.winningPrice,
                            gameDateFrom = result.gameDateFrom,
                            gameDateTo = result.gameDateTo,
                            gameDescription = result.gameDescription,
                            gameNotification = result.gameNotification,
                        ),
                        usersList = users,
                        isLoading = false
                    )
                }
                Log.d(tag, "Successfully fetched gameinfo")
            } catch (e: Exception) {
                Log.e(tag, e.toString())
                _state.update { it.copy(isLoading = false, errorMsg = e.toString()) }
            }
        }
    }

    fun errorCleaner() {_state.update { it.copy(errorMsg = "") }}
}