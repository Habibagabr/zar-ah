package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IDeleteCartItem

class DeleteCartItem(
    private val repository: IUserRepository
): IDeleteCartItem {
    override suspend fun invoke(userId: String, plantId: String) {
        repository.deleteCartItem(userId, plantId)

    }
}