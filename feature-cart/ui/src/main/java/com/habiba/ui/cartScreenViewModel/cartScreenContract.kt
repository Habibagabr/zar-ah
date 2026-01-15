package com.habiba.ui.cartScreenViewModel

import com.habiba.domain.model.CartData

sealed class CartScreenEvents(){
    data object Load : CartScreenEvents()
    data object Checkout : CartScreenEvents()
    data class DeleteItem(val item: CartData) : CartScreenEvents()
    data class IncrementItem(val item: CartData) : CartScreenEvents()
    data class DecrementItem(val item: CartData) : CartScreenEvents()
}

data class CartScreenState(
    val cartItems: List<CartData> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)