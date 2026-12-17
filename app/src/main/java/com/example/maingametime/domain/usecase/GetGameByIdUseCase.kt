package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.model.GameInfoModel
import com.example.networkkit.domain.repository.GameRepository

class GetGameByIdUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(gameId: Long): GameInfoModel {
        return repo.fetchGameInfo(gameId = gameId)
    }
}