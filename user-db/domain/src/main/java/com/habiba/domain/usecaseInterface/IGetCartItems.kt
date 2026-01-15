package com.habiba.domain.usecaseInterface

import com.habiba.domain.model.CartData

interface IGetCartItems {
    suspend operator fun invoke(
        userId: String
    ):List<CartData>

}