package com.example.maingametime.di

import com.example.maingametime.presentation.combatinfo.CombatVM
import com.example.maingametime.presentation.discovercombats.DiscoverVM
import com.example.maingametime.presentation.landing.LandingVM
import com.example.maingametime.presentation.schedule.ScheduleVM
import com.example.maingametime.presentation.signin.SignInVM
import com.example.maingametime.presentation.signup.SignUpVM
import com.example.maingametime.presentation.splash.SplashVM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val ViewModelModule = module {
    viewModelOf(::SignUpVM)
    viewModelOf(::SignInVM)
    viewModelOf(::LandingVM)
    viewModelOf(::SplashVM)
    viewModelOf(::ScheduleVM)
    viewModelOf(::DiscoverVM)
    viewModelOf(::CombatVM)
}