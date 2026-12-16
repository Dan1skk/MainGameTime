package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.model.UserInfoModel
import com.example.networkkit.domain.repository.ProfileRepository

class GetUserDataByIdUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke(userId: String): UserInfoModel {
        return repo.getUserById(userId = userId)
    }
}