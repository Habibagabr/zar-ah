package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IDeleteCartItems

class DeleteCartItems(
    private val repository: IUserRepository
): IDeleteCartItems {
    override suspend fun invoke(userId: String) {
        repository.clearCart(userId)


    }

}