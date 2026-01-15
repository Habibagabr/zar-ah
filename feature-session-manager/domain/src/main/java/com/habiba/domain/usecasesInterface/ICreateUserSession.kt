package com.habiba.domain.usecasesInterface

interface ICreateUserSession {
    operator fun invoke(
        userId: String?
    ): String
}