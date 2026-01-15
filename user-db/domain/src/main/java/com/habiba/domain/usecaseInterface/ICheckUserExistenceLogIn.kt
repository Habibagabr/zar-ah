package com.habiba.domain.usecaseInterface

interface ICheckUserExistenceLogIn {
    suspend operator fun invoke(userEmail: String, userPassword: String): Boolean
}