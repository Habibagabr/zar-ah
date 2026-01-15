package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IGetUserByEmail

class GetUserByEmail(
    private val repository: IUserRepository
): IGetUserByEmail {
    override suspend fun invoke(userEmail: String): String? {
        return repository.getUserByEmail(userEmail)
    }

}