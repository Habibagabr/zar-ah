package com.habiba.ui.signupScreen.signupViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.domain.model.UserData
import com.habiba.domain.usecaseInterface.IAddNewUser
import com.habiba.domain.usecaseInterface.ICheckIfUserExist
import com.habiba.domain.usecasesInterface.ICreateUserSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val  checkIfUserExists: ICheckIfUserExist,
    private val addNewUser: IAddNewUser,
    private val createSession: ICreateUserSession

): ViewModel() {
    private val _state = MutableStateFlow(SignupState())
    val state = _state.asStateFlow()

    fun onEvent(event: SignupEvents) {
        when (event) {
            is SignupEvents.EmailChanged -> onEmailChanged(event.value)
            is SignupEvents.NameChanged -> onNameChanged(event.value)
            is SignupEvents.PasswordChanged -> onPasswordChanged(event.value)
            is SignupEvents.ConfirmChanged -> onConfirmChanged(event.value)
            is SignupEvents.SignupPressed -> onSignupPressed(
                _state.value.userName,
                _state.value.email,
                _state.value.password,
                _state.value.confirmPassword
            )
        }
    }

    fun onNameChanged(value: String?) {
        _state.value = _state.value.copy(
            userName = value
        )
    }

    fun onEmailChanged(value: String?) {
        _state.value = _state.value.copy(
            email = value
        )
    }

    fun onPasswordChanged(value: String?) {
        _state.value = _state.value.copy(
            password = value
        )
    }

    fun onConfirmChanged(value: String?) {
        _state.value = _state.value.copy(
            confirmPassword = value
        )
    }

    fun onSignupPressed(
        userName: String?,
        email: String?,
        password: String?,
        confirmPassword: String?
    ) {
        validation(userName, email, password, confirmPassword)
        viewModelScope.launch {
            _state.value = _state.value.copy(
                loading = true
            )
            val isUserFound = checkIfUserExists(email)
            if (isUserFound) {
                _state.value = _state.value.copy(
                    signupError = "User already exists",
                    success = false,
                    loading = false
                )
            } else {
                if (_state.value.success) {
                    addNewUser(
                        UserData(
                            userName = userName ?: "",
                            email = email ?: "",
                            password = password ?: "",
                            userId = createSession(
                                userId = null
                            ),
                            loginBefore = true,
                            createdAt = System.currentTimeMillis(),
                            lastLoginAt = null
                        )
                    )
                    _state.value = _state.value.copy(
                        signupError = null,
                        success = true,
                        loading = false,
                        signupSuccess = true
                    )

                }
            }
        }


    }

    private fun validation(
        userName: String?,
        email: String?,
        password: String?,
        confirmPassword: String?
    ) {
        if (userName.isNullOrBlank()) {
            _state.value = _state.value.copy(
                userNameError = "User name is required",
                success = false
            )

        } else {
            _state.value = _state.value.copy(
                userNameError = null,
                success = true
            )
        }

        if (!email.isNullOrBlank()) {
            if (email.contains(" ") || !email.contains("@gmail.com")) {
                _state.value = _state.value.copy(
                    emailError = "Invalid email formate",
                    success = false

                )
            } else {
                _state.value = _state.value.copy(
                    emailError = null,
                    success = true
                )
            }
        }
        if (email.isNullOrBlank()) {
            _state.value = _state.value.copy(
                emailError = "Email is required",
                success = false

            )
        }


        if (!password.isNullOrBlank()) {
            if (password.length >= 8) {
                if (!password.any { it.isUpperCase() } && !password.any { it.isDigit() } && !password.any { !it.isLetterOrDigit() }) {
                    _state.value = _state.value.copy(
                        passwordError = "Password must contain at least one capital letter, one special character, and one number",
                        success = false

                    )
                }
                else{
                    _state.value = _state.value.copy(
                        passwordError = null,
                        success = true
                    )
                }

            } else {
                _state.value = _state.value.copy(
                    passwordError = "Password must be at least 8 characters long",
                    success = false

                )

            }
        }
        else if(password.isNullOrBlank()){
            _state.value = _state.value.copy(
                passwordError = "Password is required",
                success = false
            )
        }
        else{
            _state.value = _state.value.copy(
                passwordError = null,
                success = true
            )
        }

        if (confirmPassword.isNullOrBlank()) {
            _state.value = _state.value.copy(
                confirmPasswordError = "Confirm password is required",
                success = false

            )
        }
        else if(!confirmPassword.isBlank()){
            if (password != confirmPassword) {
                _state.value = _state.value.copy(
                    confirmPasswordError = "Passwords do not match",
                    success = false

                )
            }
            else{
                _state.value = _state.value.copy(
                    confirmPasswordError = null,
                    success = true
                )
            }
        }


    }


}








