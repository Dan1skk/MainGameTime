package com.example.maingametime.domain.usecase

import com.example.networkkit.domain.model.GameInfoModel
import com.example.networkkit.domain.repository.GameRepository

class GetGamesUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(): List<GameInfoModel> {
        return repo.fetchGameList()
    }
}