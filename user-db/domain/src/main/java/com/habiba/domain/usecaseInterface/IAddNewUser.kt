package com.habiba.domain.usecaseInterface

import com.habiba.domain.model.UserData

interface IAddNewUser {
    suspend  operator fun invoke(user: UserData)
}