package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.repository.AuthRepository

class GetUserIdUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(): String {
        return repo.GetUserId()
    }
}