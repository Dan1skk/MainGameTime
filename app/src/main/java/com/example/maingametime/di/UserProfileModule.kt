package com.example.maingametime.di

import com.example.maingametime.domain.usecase.FetchUserDataUseCase
import com.example.maingametime.domain.usecase.GetAllUsersUseCase
import com.example.maingametime.domain.usecase.GetUserDataByIdUseCase
import com.example.networkkit.data.repository.ProfileRepositoryImpl
import com.example.networkkit.domain.repository.ProfileRepository
import org.koin.dsl.module

val UserProfileModule = module {
    single<ProfileRepository> { ProfileRepositoryImpl() }

    factory { FetchUserDataUseCase(get()) }
    factory { GetUserDataByIdUseCase(get()) }
    factory { GetAllUsersUseCase(get()) }
}