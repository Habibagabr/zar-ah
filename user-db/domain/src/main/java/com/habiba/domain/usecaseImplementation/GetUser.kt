package com.habiba.domain.usecaseImplementation

import com.habiba.domain.model.UserData
import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IGetUser

class GetUser(
    val repository: IUserRepository
): IGetUser {
    override suspend fun invoke(userId: String): UserData? {
        return repository.getUserById(userId)
    }
}