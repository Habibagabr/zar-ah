package com.habiba.domain.usecases.usecasesInterface

import com.habiba.domain.model.AuthUser
import com.habiba.domain.model.SignUpRequest
import com.habiba.domain.model.SignUpResult
import com.habiba.domain.usecases.signup.impl.SignupValidationResult

interface ISignUp {
        operator fun invoke(
            name: String,
            email: String,
            password: String,
            confirmPassword: String
        ): SignupValidationResult
    }
