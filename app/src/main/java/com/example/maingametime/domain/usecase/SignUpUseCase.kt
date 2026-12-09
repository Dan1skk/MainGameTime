package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.model.UserInfoModel
import com.example.networkkit.domain.repository.AuthRepository

class SignUpUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(mail: String, pass: String, userInfoModel: UserInfoModel) {
        repo.SignUpWithEmail(
            mail = mail,
            pass = pass,
            userInfoModel = userInfoModel
        )
    }
}