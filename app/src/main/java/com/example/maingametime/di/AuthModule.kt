package com.example.maingametime.di

import com.example.maingametime.domain.usecase.GetUserIdUseCase
import com.example.maingametime.domain.usecase.LogOutUseCase
import com.example.maingametime.domain.usecase.SignInUseCase
import com.example.maingametime.domain.usecase.SignUpUseCase
import com.example.networkkit.data.repository.AuthRepositoryImpl
import com.example.networkkit.domain.repository.AuthRepository
import org.koin.dsl.module

val AuthModule = module {
    single<AuthRepository> { AuthRepositoryImpl() }

    factory { SignUpUseCase(get()) }
    factory { SignInUseCase(get()) }
    factory { GetUserIdUseCase(get()) }
    factory { LogOutUseCase(get()) }
}