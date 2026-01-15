package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.ICheckUserExistenceLogIn

class CheckUserExistenceLogIn(
    private val repository: IUserRepository
): ICheckUserExistenceLogIn {
    override suspend fun invoke(
        userEmail: String,
        userPassword: String
    ): Boolean {
        return repository.checkIfUserExist(userEmail, userPassword)

    }

}