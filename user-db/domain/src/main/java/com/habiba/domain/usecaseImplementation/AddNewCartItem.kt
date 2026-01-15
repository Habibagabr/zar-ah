package com.habiba.domain.usecaseImplementation

import com.habiba.domain.model.CartData
import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IAddNewCartItem
import jdk.internal.net.http.common.Log

class AddNewCartItem(
    val repository: IUserRepository
) : IAddNewCartItem {
    override suspend fun invoke(cartItem: CartData) {
        repository.insertNewPlantToCart(cartItem)

    }

}