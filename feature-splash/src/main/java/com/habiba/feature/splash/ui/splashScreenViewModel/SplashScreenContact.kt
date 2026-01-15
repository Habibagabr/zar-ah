package com.habiba.feature.splash.ui.splashScreenViewModel

sealed class SplashScreenEvents(){
    object Loading: SplashScreenEvents()
}

data class SplashScreenState(
    val isLoading: Boolean = true,
    val loggedBefore: Boolean = false
)