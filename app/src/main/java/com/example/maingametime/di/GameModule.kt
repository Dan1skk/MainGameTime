package com.example.maingametime.di

import com.example.maingametime.domain.usecase.CreateGameUseCase
import com.example.maingametime.domain.usecase.GetGameByIdUseCase
import com.example.maingametime.domain.usecase.GetGamesUseCase
import com.example.networkkit.data.repository.GameRepositoryImpl
import com.example.networkkit.domain.repository.GameRepository
import org.koin.dsl.module

val GameModule = module {
    single<GameRepository> { GameRepositoryImpl() }

    factory { CreateGameUseCase(get()) }
    factory { GetGamesUseCase(get()) }
    factory { GetGameByIdUseCase(get()) }
}