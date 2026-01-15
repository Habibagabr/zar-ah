package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.ICheckIfUserExist

class CheckIfUserExists( val userRepository: IUserRepository) : ICheckIfUserExist {
    override suspend fun invoke(userEmail: String?): Boolean {
        return userRepository.checkIfUserExist(userEmail)
    }

}

