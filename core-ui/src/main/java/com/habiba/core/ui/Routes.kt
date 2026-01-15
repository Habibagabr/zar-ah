package com.habiba.core.ui

import kotlinx.serialization.Serializable

sealed interface AppRoute

@Serializable
data object Home

@Serializable
data object SplashScreen

@Serializable
data class Details(val plantId: String)

@Serializable
data class DetailsCategory(val plantId: String)

@Serializable
data object Camera

@Serializable
data object Watering

@Serializable
data object Profile

@Serializable
data object Cart

@Serializable
data object ChatBot

@Serializable
object LogIn

@Serializable
object SignUp

@Serializable
object ForgotPassword

@Serializable
object WelcomeScreen

@Serializable
object SearchScreen







