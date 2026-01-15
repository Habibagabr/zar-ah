package com.habiba.domain.usecaseInterface

interface IUpdateUserName {
    suspend operator fun invoke(userId: String,userName: String)

}