package com.example.maingametime.presentation.signin

data class SignInState(
    val emailInput: String = "",
    val passInput: String = "",
    val isLoading: Boolean = false,
    val errorMsg: String = "",
    val signInComplete: Boolean = false
)