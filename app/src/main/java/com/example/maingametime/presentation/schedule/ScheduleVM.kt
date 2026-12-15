package com.example.maingametime.presentation.schedule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maingametime.domain.usecase.CreateGameUseCase
import com.example.networkkit.domain.model.GameInfoModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ScheduleVM(
    private val createGameUseCase: CreateGameUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(ScheduleState())
    val state: StateFlow<ScheduleState> = _state.asStateFlow()

    private val images = listOf(
        "",
        "",
        ""
    )

    fun onPublish() {
        if (_state.value.gameName.isNotBlank() &&
            _state.value.categoryGame.isNotBlank() &&
            _state.value.winningPrice.isNotBlank() &&
            _state.value.dateFrom.isNotBlank() &&
            _state.value.dateTo.isNotBlank() &&
            _state.value.timeFrom.isNotBlank() &&
            _state.value.timeTo.isNotBlank() &&
            _state.value.description.isNotBlank()
        ) {
            viewModelScope.launch {
                _state.update { it.copy(isLoading = true) }
                try {
                    val imgRes = if (_state.value.categoryGame == "image") images.random() else ""

                    createGameUseCase(
                        gameInfoModel = GameInfoModel(
                            gameName = _state.value.gameName,
                            gameCategory = _state.value.categoryGame,
                            winningPrice = _state.value.winningPrice.toInt(),
                            gameDateFrom = "${_state.value.dateFrom} ${_state.value.timeFrom}",
                            gameDateTo = "${_state.value.dateTo} ${_state.value.timeTo}",
                            gameDescription = _state.value.description,
                            gameNotification = _state.value.isNotifyEnabled,
                            imageUrl = imgRes
                        )
                    )
                    _state.update { it.copy(isLoading = false, isGameCreated = true) }
                } catch (e: Exception) {
                    _state.update { it.copy(isLoading = false, errorMsg = e.toString()) }
                }
            }
        } else {
            _state.update { it.copy(errorMsg = "Bad Input Data") }
        }
    }


    fun gameNameUpdate(newName: String) {
        _state.update { it.copy(gameName = newName) }
    }

    fun gameCategoryUpdate(newCategory: String) {
        _state.update { it.copy(categoryGame = newCategory) }
    }

    fun winPriceUpdate(newPrice: String) {
        if (newPrice.all { it.isDigit() }) {
            _state.update { it.copy(winningPrice = newPrice) }
        }
    }

    fun dateFromUpdate(newDateFrom: String) {
        _state.update { it.copy(dateFrom = newDateFrom) }
    }

    fun timeFromUpdate(newTimeFrom: String) {
        _state.update { it.copy(timeFrom = newTimeFrom) }
    }

    fun dateToUpdate(newDateTo: String) {
        _state.update { it.copy(dateTo = newDateTo) }
    }

    fun timeToUpdate(newTimeTo: String) {
        _state.update { it.copy(timeTo = newTimeTo) }
    }

    fun descriptionUpdate(newDesc: String) {
        _state.update { it.copy(description = newDesc) }
    }

    fun notifySwitch() {
        _state.value.isNotifyEnabled != _state.value.isNotifyEnabled
    }
}