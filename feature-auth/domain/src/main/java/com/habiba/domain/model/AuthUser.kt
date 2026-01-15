package com.habiba.domain.model

data class AuthUser(
    val id: Long,
    val email: String,
    val name: String,
    val password: String
)

data class SignUpRequest(
    val name: String?,
    val email: String,
    val password: String,
    val confirm: String
)


data class FieldErrors(
    val email: String?=null,
    val password: String?=null,
    val name: String?=null,
    val confirm: String? = null

)
{
    val hasErrors: Boolean
        get() = listOfNotNull(email, password, name, confirm).isNotEmpty()
}
sealed interface SignUpResult {
    data class Ok(val user: AuthUser): SignUpResult
    data class Invalid(val errors: FieldErrors): SignUpResult
    data class Error(val message: String): SignUpResult
}

