package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.model.GameInfoModel
import com.example.networkkit.domain.repository.GameRepository

class CreateGameUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(gameInfoModel: GameInfoModel) {
        return repo.createGame(gameInfoModel = gameInfoModel)
    }
}