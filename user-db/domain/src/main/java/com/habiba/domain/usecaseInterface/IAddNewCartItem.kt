package com.habiba.domain.usecaseInterface

import com.habiba.domain.model.CartData

interface IAddNewCartItem {
    suspend operator fun invoke(cartItem: CartData)

}