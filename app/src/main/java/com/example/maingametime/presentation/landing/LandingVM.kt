package com.example.maingametime.presentation.landing

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maingametime.domain.usecase.FetchUserDataUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LandingVM(
    private val fetchUserDataUseCase: FetchUserDataUseCase
): ViewModel() {
    private val _state = MutableStateFlow(LandingState())
    val state: StateFlow<LandingState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                val data = fetchUserDataUseCase()
                _state.update { it.copy(userInfoModel = data) }
            } catch (e: Exception) {
                Log.e("LandingVm", "Error fetch userdata")
            }
        }
    }
}