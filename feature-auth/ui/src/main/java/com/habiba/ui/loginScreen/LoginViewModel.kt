package com.habiba.ui.loginScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.domain.usecaseInterface.ICheckUserExistenceLogIn
import com.habiba.domain.usecaseInterface.IGetUserByEmail
import com.habiba.domain.usecasesInterface.ICreateUserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel@Inject constructor(
    private val checkUserExistenceLogIn: ICheckUserExistenceLogIn,
    private val saveUserSession: ICreateUserSession,
    private val getUserByEmail: IGetUserByEmail
): ViewModel(){

    // mutable < - changing the value , state flow
    private val _state = MutableStateFlow(LoginState())
    val state : StateFlow<LoginState> = _state // to be immutable

    fun onEvents(events: LoginEvents){
        when(events){
            is LoginEvents.EmailChanged -> onEmailChanged(events.value)
            is LoginEvents.PasswordChanged -> onPasswordChanged(events.value)
            is LoginEvents.LoginPressed -> onLoginPressed(
                _state.value.userEmail,
                _state.value.userPassword
            )
        }


    }

    private fun onEmailChanged(value: String?) {
        _state.value = _state.value.copy(
            userEmail = value
        )
    }
    private fun onPasswordChanged(value: String?) {
        _state.value = _state.value.copy(
            userPassword = value
        )

    }
    private fun onLoginPressed(userEmail: String?, userPassword: String?) {
        validation(userEmail, userPassword)
        if (_state.value.validationSuccess) {
            viewModelScope.launch {
                val result = checkUserExistenceLogIn(userEmail!!, userPassword!!)
                if (result) {
                    val userId = getUserByEmail(userEmail)
                    saveUserSession(userId)
                    _state.value = _state.value.copy(loginSuccess = true)
                } else {
                    _state.value = _state.value.copy(loginSuccess = false)
                }
            }
        }
    }

    private fun validation(email: String?, password: String?) {
        if (!email.isNullOrBlank()) {
            if (email.contains(" ") || !email.contains("@gmail.com")) {
                _state.value = _state.value.copy(
                    emailError = "Invalid email formate",
                    validationSuccess = false

                )
            } else {
                _state.value = _state.value.copy(
                    emailError = null,
                    validationSuccess = true
                )

            }
        }
        if (email.isNullOrBlank()) {
            _state.value = _state.value.copy(
                emailError = "Email is required",
                validationSuccess = false

            )
        }


        if (!password.isNullOrBlank()) {
            if (password.length >= 8) {
                if (!password.any { it.isUpperCase() } && !password.any { it.isDigit() } && !password.any { !it.isLetterOrDigit() }) {
                    _state.value = _state.value.copy(
                        passwordError = "Password must contain at least one capital letter, one special character, and one number",
                        validationSuccess = false

                    )
                }
                else{
                    _state.value = _state.value.copy(
                        passwordError = null,
                        validationSuccess = true
                    )
                }

            } else {
                _state.value = _state.value.copy(
                    passwordError = "Password must be at least 8 characters long",
                    validationSuccess = false

                )

            }
        }
        else if(password.isNullOrBlank()){
            _state.value = _state.value.copy(
                passwordError = "Password is required",
                validationSuccess = false
            )
        }
        else{
            _state.value = _state.value.copy(
                passwordError = null,
                validationSuccess = true
            )
        }


    }


}