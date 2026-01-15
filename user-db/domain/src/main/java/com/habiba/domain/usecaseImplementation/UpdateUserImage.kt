package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IUpdateUserImage

class UpdateUserImage(
    private val repository: IUserRepository
): IUpdateUserImage {
    override suspend fun invoke(userId: String, userImage: String) {
        repository.updateUserImage(userId, userImage)

    }

}