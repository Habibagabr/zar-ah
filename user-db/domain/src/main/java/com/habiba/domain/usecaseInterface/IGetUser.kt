package com.habiba.domain.usecaseInterface

import com.habiba.domain.model.UserData

interface IGetUser {
    suspend operator fun invoke(
        userId: String
    ): UserData?

}