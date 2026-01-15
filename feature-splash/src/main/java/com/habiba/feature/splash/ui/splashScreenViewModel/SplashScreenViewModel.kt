package com.habiba.feature.splash.ui.splashScreenViewModel

import androidx.lifecycle.ViewModel
import com.habiba.feature.splash.domain.usecasesinterface.ICheckUserExistenceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class SplashScreenViewModel@Inject constructor(
    private val checkUserExistenceUseCase: ICheckUserExistenceUseCase // true , user is logged in , false user is not logged in
): ViewModel() {
    private val _state = MutableStateFlow(SplashScreenState())
    val state = _state.asStateFlow()

    fun onEvent(event: SplashScreenEvents){
        when(event){
            is SplashScreenEvents.Loading -> onLoading()
        }
    }

    private fun onLoading(){
        val isFirstTime = checkUserExistenceUseCase()
        _state.value = state.value.copy(
            loggedBefore = isFirstTime,
            isLoading = false
        )

    }






}