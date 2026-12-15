package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.repository.AuthRepository

class SignInUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(mailInput: String, passInput: String) {
        repo.SignInWithEmail(
            mail = mailInput,
            pass = passInput
        )
    }
}