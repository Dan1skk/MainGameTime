package com.example.maingametime.presentation.discovercombats

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maingametime.domain.usecase.GetAllUsersUseCase
import com.example.maingametime.domain.usecase.GetGamesUseCase
import com.example.maingametime.domain.usecase.GetUserDataByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DiscoverVM(
    private val getGamesUseCase: GetGamesUseCase,
    private val getAllUsersUseCase: GetAllUsersUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(DiscoverState())
    val state: StateFlow<DiscoverState> = _state.asStateFlow()

    private val tag: String = "DiscoverVM"

    init {
        loadGames()
    }

    fun loadGames() {
        Log.d(tag, "Loading games...")
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val games = getGamesUseCase()
                val users = getAllUsersUseCase()

                val trendingGames = getGamesUseCase().sortedByDescending { it.winningPrice }.take(4)
                val latestGames = getGamesUseCase().sortedByDescending { it.createdAt }.take(4)

                _state.update {
                    it.copy(
                        allGames = games,
                        usersList = users,
                        trendingGames = trendingGames,
                        latestGames = latestGames,
                        isLoading = false,

                    )
                }
                Log.d(tag, "Successfully fetched games list")
            } catch (e: Exception) {
                Log.e(tag, e.toString())
                _state.update { it.copy(isLoading = false, errorMsg = e.toString()) }
            }
        }
    }

    fun searchUpdate(newSearch: String) {
        _state.update { it.copy(searchQuery = newSearch) }
    }

    fun errorCleaner() {
        _state.update { it.copy(errorMsg = "") }
    }
}