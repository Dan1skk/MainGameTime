package com.example.maingametime

import kotlinx.serialization.Serializable

@Serializable
object Splash

@Serializable
object OnBoard

@Serializable
object SignUp

@Serializable
object SignIn

@Serializable
object Landing

@Serializable
object Schedule

@Serializable
object Discover

@Serializable
data class CombatInfo(val gameID: Long)