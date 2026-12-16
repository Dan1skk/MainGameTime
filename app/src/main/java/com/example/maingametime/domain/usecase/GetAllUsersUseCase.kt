package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.model.UserInfoModel
import com.example.networkkit.domain.repository.ProfileRepository

class GetAllUsersUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke(): List<UserInfoModel> {
        return repo.getAllUsers()
    }
}