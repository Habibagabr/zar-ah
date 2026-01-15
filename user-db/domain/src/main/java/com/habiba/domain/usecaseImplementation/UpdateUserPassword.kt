package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IUpdateUserPassword

class UpdateUserPassword(
    private val repository: IUserRepository
): IUpdateUserPassword {
    override suspend fun invoke(id: String, newPassword: String) {
        repository.updatePassword(id, newPassword)
    }
}