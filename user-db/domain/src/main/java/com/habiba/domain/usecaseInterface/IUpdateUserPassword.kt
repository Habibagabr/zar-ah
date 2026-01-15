package com.habiba.domain.usecaseInterface

interface IUpdateUserPassword {
    suspend operator fun invoke(id: String, newPassword: String)

}