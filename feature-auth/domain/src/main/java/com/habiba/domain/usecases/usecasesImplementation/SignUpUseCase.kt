package com.habiba.domain.usecases.signup.impl

import com.habiba.domain.usecases.usecasesInterface.ISignUp
import javax.inject.Inject

data class SignupValidationResult(
    val isSuccess: Boolean,
    val nameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null
)

class SignUpUseCase @Inject constructor() : ISignUp {
    override fun invoke(
        name: String,
        email: String,
        password: String,
        confirmPassword: String
    ): SignupValidationResult {

        var hasError = false
        var nameError: String? = null
        var emailError: String? = null
        var passwordError: String? = null
        var confirmPasswordError: String? = null

        if (name.isBlank()) {
            nameError = "Name cannot be empty"
            hasError = true
        }

        if (!email.contains("@gmail.com")) {
            emailError = "Email must be a valid Gmail address"
            hasError = true
        }

        if (password.length < 8) {
            passwordError = "Password must be at least 8 characters"
            hasError = true
        }

        if (confirmPassword != password) {
            confirmPasswordError = "Passwords do not match"
            hasError = true
        }

        return SignupValidationResult(
            isSuccess = !hasError,
            nameError = nameError,
            emailError = emailError,
            passwordError = passwordError,
            confirmPasswordError = confirmPasswordError
        )
    }
}
