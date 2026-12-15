package com.example.maingametime.presentation.signup

data class SignUpState(
    val fullName: String = "",
    val userName: String = "",
    val phoneNumber: String = "",
    val emailInput: String = "",
    val passInput: String = "",
    val passConfirm: String = "",
    val isLoading: Boolean = false,
    val errorMsg: String = "",
    val signUpComplete: Boolean = false
)