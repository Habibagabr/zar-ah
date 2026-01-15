package com.habiba.domain.usecaseImplementation

import com.habiba.domain.model.UserData
import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IAddNewUser

class AddNewUser(
    val repository: IUserRepository
): IAddNewUser{
    override suspend fun invoke(user: UserData) {
        repository.addNewUser(user)
    }
}