package com.habiba.ui.signupScreen.signupViewModel

import androidx.compose.runtime.MutableState
import kotlinx.coroutines.flow.MutableStateFlow

sealed class SignupEvents(){
    data class NameChanged(val value: String?): SignupEvents()
    data class EmailChanged(val value: String?): SignupEvents()
    data class PasswordChanged(val value: String?): SignupEvents()
    data class ConfirmChanged(val value:String?): SignupEvents()
    data class SignupPressed(
        val userName: String?,
        val email: String?,
        val password: String?,
        val confirmPassword: String?
    ): SignupEvents()
}

data class SignupState(
    var loading: Boolean = false,
    var userName:String? = null,
    var email:String? = null,
    var password:String? = null,
    var confirmPassword:String? = null,
    var userNameError:String? = null,
    var emailError:String? = null,
    var passwordError:String? = null,
    var confirmPasswordError:String? = null,
    var success:Boolean = false,
    var signupError:String? = null,
    var signupSuccess:Boolean = false
)
