package com.habiba.domain.usecaseInterface

interface IGetUserByEmail {
    suspend operator fun invoke(userEmail: String): String?
}