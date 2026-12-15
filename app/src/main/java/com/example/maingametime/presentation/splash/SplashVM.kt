package com.example.maingametime.presentation.splash

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maingametime.domain.usecase.GetUserIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SplashVM(
    private val getUserIdUseCase: GetUserIdUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<Boolean?>(null)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                val userId = getUserIdUseCase()
                if (userId.isNotBlank()) {
                    _state.value = true
                } else _state.value = false
            } catch (e: Exception) {
                Log.d("Splash", e.toString())
                _state.value = false
            }
        }
    }
}