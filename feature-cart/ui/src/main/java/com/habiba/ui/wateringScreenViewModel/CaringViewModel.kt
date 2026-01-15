package com.habiba.ui.wateringScreenViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.domain.model.CaringData
import com.habiba.domain.usecaseInterface.IGetCaringItems
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CaringViewModel @Inject constructor(
    private val getCaringItemsUseCase: IGetCaringItems,
//    private val deleteCaringItemUseCase: IDeleteCaringItem
) : ViewModel() {

    private val _state = MutableStateFlow(CaringScreenState())
    val state: StateFlow<CaringScreenState> = _state.asStateFlow()

    init {
        onEvent(CaringScreenEvents.Load)
    }

    fun onEvent(event: CaringScreenEvents) {
        when (event) {
            is CaringScreenEvents.Load -> loadCaringItems()
//            is CaringScreenEvents.DeleteItem -> deleteItem(event.itemId)
        }
    }

    private fun loadCaringItems() {
        viewModelScope.launch {
            try {
                val items: List<CaringData> = getCaringItemsUseCase(userId = "1")
                _state.value = CaringScreenState(
                    caringItems = items,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _state.value = CaringScreenState(
                    caringItems = emptyList(),
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

//    private fun deleteItem(itemId: String) {
//        viewModelScope.launch {
//            try {
//                deleteCaringItemUseCase(itemId)
//                loadCaringItems()
//            } catch (e: Exception) {
//                _state.value = _state.value.copy(
//                    error = e.message
//                )
//            }
//        }
//    }
}
