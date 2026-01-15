package com.habiba.domain.usecaseInterface

interface ICheckIfUserExist {
    suspend operator fun invoke(userEmail: String?): Boolean
}