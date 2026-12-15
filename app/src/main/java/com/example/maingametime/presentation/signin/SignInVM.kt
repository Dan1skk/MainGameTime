package com.example.maingametime.presentation.signin

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maingametime.domain.usecase.SignInUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignInVM(
    private val signInUseCase: SignInUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(SignInState())
    val state: StateFlow<SignInState> = _state.asStateFlow()


    fun OnSignIn() {
        Log.d("SignInVM", "Кнопка нажата")
        viewModelScope.launch {
            try {
                _state.update { it.copy(isLoading = true) }

                signInUseCase(
                    mailInput = _state.value.emailInput,
                    passInput = _state.value.passInput
                )

                _state.update { it.copy(isLoading = false, signInComplete = true) }
                Log.d("SIGNINVM", "авторизация успешна")
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, errorMsg = e.toString()) }
                Log.d("SIGNINVM", "авторизация не удалась")
            }
        }
    }

    fun EmailUpdate(newEmail: String) {
        _state.update {
            it.copy(emailInput = newEmail)
        }
    }

    fun PassUpdate(newVal: String) {
        _state.update {
            it.copy(passInput = newVal)
        }
    }

    fun ErrorMsgCleaner() {
        _state.update {
            it.copy(errorMsg = "")
        }
    }
}