package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.repository.AuthRepository

class LogOutUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke() {
        return repo.LogOut()
    }
}