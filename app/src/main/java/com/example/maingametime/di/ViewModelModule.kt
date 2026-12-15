package com.example.maingametime.di

import com.example.maingametime.presentation.landing.LandingVM
import com.example.maingametime.presentation.signin.SignInVM
import com.example.maingametime.presentation.signup.SignUpVM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val ViewModelModule = module {
    viewModelOf(::SignUpVM)
    viewModelOf(::SignInVM)
    viewModelOf(::LandingVM)
}