package com.habiba.ui.cartScreenViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.domain.model.CaringData
import com.habiba.domain.model.CartData
import com.habiba.domain.usecaseInterface.IAddNewCaringItem
import com.habiba.domain.usecaseInterface.IDecrementQuantity
import com.habiba.domain.usecaseInterface.IDeleteCartItem
import com.habiba.domain.usecaseInterface.IDeleteCartItems
import com.habiba.domain.usecaseInterface.IGetCartItems
import com.habiba.domain.usecaseInterface.IIncrementQuantity
import com.habiba.domain.usecasesInterface.GetUserSharedPreferenceInterface
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val getCartItemsUseCase: IGetCartItems,
    private val deleteCartItemsUseCase: IDeleteCartItems,
    private val deleteCartItemUseCase: IDeleteCartItem,
    private val insertPlantCare: IAddNewCaringItem,
    private val incrementQuantityUseCase: IIncrementQuantity,
    private val decrementQuantityUseCase: IDecrementQuantity,
    private val getUserId: GetUserSharedPreferenceInterface

    ) : ViewModel() {

    private val _state = MutableStateFlow(CartScreenState())
    val state: StateFlow<CartScreenState> = _state.asStateFlow()

    init {
        onEvent(CartScreenEvents.Load)
    }

    fun onEvent(event: CartScreenEvents) {
        when (event) {
            is CartScreenEvents.Load -> onCartScreenLoading()
            is CartScreenEvents.DeleteItem -> onDeleteItem(event.item)
            is CartScreenEvents.Checkout -> onCheckout()
            is CartScreenEvents.DecrementItem -> {
                _state.value=_state.value.copy(
                cartItems = _state.value.cartItems.map {
                    if (it.plantId == event.item.plantId) {
                        if (it.quantity > 0) {
                            it.copy(quantity = it.quantity - 1)
                        }
                        else it
                    }
                    else {
                        it
                    }

                }
            )
                viewModelScope.launch {
                    decrementQuantityUseCase(
                        userId = "1",
                        plantId = event.item.plantId,
                        newQuantity = 1

                    )
                }
            }
            is CartScreenEvents.IncrementItem -> {_state.value=_state.value.copy(
                cartItems = _state.value.cartItems.map {
                    if (it.plantId == event.item.plantId) {
                        it.copy(quantity = it.quantity + 1)
                    } else {
                        it
                    }
                }
            )
                viewModelScope.launch {
                    incrementQuantityUseCase(
                        userId = "1",
                        plantId = event.item.plantId,
                        newQuantity = 1
                    )
                }

            }
        }
    }

    private fun onCartScreenLoading() {
        viewModelScope.launch {
            try {
                _state.value = _state.value.copy(isLoading = true)
                val items: List<CartData> = getCartItemsUseCase(getUserId())
                _state.value = CartScreenState(
                    cartItems = items,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _state.value = CartScreenState(
                    cartItems = emptyList(),
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    private fun onDeleteItem(item: CartData) {
        viewModelScope.launch {
            try {
                deleteCartItemUseCase(getUserId(), item.plantId)
                // remove from UI state
                val updated = _state.value.cartItems.filterNot { it.plantId == item.plantId }
                _state.value = _state.value.copy(cartItems = updated)
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }

    private fun onCheckout() {
        viewModelScope.launch {
            try {
                val currentItems = _state.value.cartItems

                currentItems.forEach { item ->
                    insertPlantCare(
                        CaringData(
                            userId = getUserId(),
                            plantId = item.plantId,
                            plantName = item.plantName,
                            plantImage = item.plantImage,
                            wateringAmount = 1,
                            wateringUnit = "ml",
                            wateringFrequencyDays = 7,
                            lastWateredDate = null,
                            fertAmount = null,
                            fertFrequencyDays = null,
                            fertUnit = null,
                            humidity = null

                        )
                    )
                }

                // 2) clear cart items from DB
                deleteCartItemsUseCase(
                    userId = "1"
                )

                // 3) update UI state
                _state.value = CartScreenState(
                    cartItems = emptyList(),
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message)
            }
        }
    }
}
