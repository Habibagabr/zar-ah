package com.habiba.domain.usecaseImplementation

import com.habiba.domain.model.CartData
import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IGetCartItems

class GetAllCartItems(
    val repository: IUserRepository
): IGetCartItems{
    override suspend fun invoke(userId: String): List<CartData> {
        return repository.getCartItems(userId)
    }
}