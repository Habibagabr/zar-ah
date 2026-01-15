package com.habiba.ui.loginScreen

sealed class LoginEvents(){
    data class EmailChanged(val value:String?):LoginEvents()
    data class PasswordChanged(val value:String?):LoginEvents()
    object LoginPressed:LoginEvents()
}


data class LoginState(
    val loading:Boolean=false,
    val userEmail:String? = "",
    val userPassword:String? = "",
    val emailError:String? = null,
    val passwordError:String? = null,
    val validationSuccess:Boolean = false,
    val loginSuccess:Boolean = false

)