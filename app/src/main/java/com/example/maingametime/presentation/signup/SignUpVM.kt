package com.example.maingametime.presentation.signup

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maingametime.domain.usecase.SignUpUseCase
import com.example.networkkit.domain.model.UserInfoModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignUpVM(
    private val signUpUseCase: SignUpUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(SignUpState())
    val state: StateFlow<SignUpState> = _state.asStateFlow()

    fun OnSignUp() {
        if (Patterns.EMAIL_ADDRESS.matcher(_state.value.emailInput).matches() &&
            _state.value.passInput == _state.value.passConfirm &&
            _state.value.passInput.any { it.isDigit() } &&
            _state.value.passInput.any { it.isUpperCase() } &&
            _state.value.passInput.length >= 6
        ) {
            _state.update { it.copy(isLoading = true) }
            viewModelScope.launch {
                try {
                    signUpUseCase(
                        mail = _state.value.emailInput,
                        pass = _state.value.passInput,
                        userInfoModel = UserInfoModel(
                            fullName = _state.value.fullName,
                            userName = _state.value.userName,
                            phoneNumber = _state.value.phoneNumber
                        )
                    )
                    _state.update { it.copy(isLoading = false, signUpComplete = true) }
                } catch (e: Exception) {
                    _state.update { it.copy(isLoading = false, errorMsg = e.toString()) }
                }
            }
        } else {
            _state.update { it.copy(errorMsg = "Bad input data") }
        }
    }


    fun ErrorMsgCleaner() {
        _state.update { it.copy(errorMsg = "") }
    }
    fun FullNameUpdate(newFullName: String) {
        _state.update {
            it.copy(fullName = newFullName)
        }
    }

    fun UserNameUpdate(newUsrName: String) {
        _state.update {
            it.copy(userName = newUsrName)
        }
    }

    fun PhoneNumberUpdate(newPhoneNumber: String) {
        _state.update {
            it.copy(phoneNumber = newPhoneNumber)
        }
    }

    fun EmailUpdate(newEmail: String) {
        _state.update {
            it.copy(emailInput = newEmail)
        }
    }

    fun PasswordUpdate(newPass: String) {
        _state.update {
            it.copy(passInput = newPass)
        }
    }

    fun PassConfirmUpdate(newPassConf: String) {
        _state.update {
            it.copy(passConfirm = newPassConf)
        }
    }

}