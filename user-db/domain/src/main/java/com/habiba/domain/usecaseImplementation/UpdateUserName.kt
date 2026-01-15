package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IUpdateUserName

class UpdateUserName(
    private val userRepository: IUserRepository
): IUpdateUserName {
    override suspend fun invoke(userId: String, userName: String) {
        userRepository.updateUserName(userId,userName)

    }


}