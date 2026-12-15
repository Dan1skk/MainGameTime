package com.example.maingametime.presentation.landing

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maingametime.domain.usecase.FetchUserDataUseCase
import com.example.maingametime.domain.usecase.LogOutUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LandingVM(
    private val fetchUserDataUseCase: FetchUserDataUseCase,
    private val logOutUseCase: LogOutUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(LandingState())
    val state: StateFlow<LandingState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val data = fetchUserDataUseCase()
                _state.update { it.copy(userInfoModel = data, isLoading = false) }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false) }
                Log.e("LandingVm", "Error fetch userdata")
            }
        }
    }

    fun onLogOut() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                logOutUseCase()
                _state.update { it.copy(loggedOut = true, isLoading = false) }
                Log.d("LandingVm", "Logged out")
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false) }
                Log.e("LandingVmM", "Logg out error")
            }
        }
    }
}