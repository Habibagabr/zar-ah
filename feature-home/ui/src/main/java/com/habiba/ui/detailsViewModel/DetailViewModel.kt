package com.habiba.ui.detailsViewModel

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.domain.model.PlantItem
import com.habiba.domain.model.ShopPlant
import com.habiba.domain.useCases.iDetailsUseCase.IGetPlantById
import com.habiba.domain.usecaseInterface.IDecrementQuantity
import com.habiba.domain.usecaseInterface.IIncrementQuantity
import com.habiba.ui.shopsList.SharedShopsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val getPlantById: IGetPlantById,
    private val incrementQuantity: IIncrementQuantity,
    private val decrementQuantity: IDecrementQuantity,
) : ViewModel() {

    private val _detailState = MutableStateFlow(DetailState())
    val detailState: StateFlow<DetailState> = _detailState

    val shops: StateFlow<List<ShopPlant>> = SharedShopsState.shops

    fun onEvent(event: DetailsEvents) {
        when (event) {
            DetailsEvents.Load -> detailsScreenLoading()

            is DetailsEvents.DecrementQuantity ->
                decrementPlantQuantity(event.plantId, event.userId)

            is DetailsEvents.IncrementQuantity ->
                incrementPlantQuantity(event.plantId, event.userId)

            is DetailsEvents.ColorClicked -> {
                _detailState.update {
                    it.copy(selectedImageUrl = event.imageUrl)
                }
            }

            is DetailsEvents.OptionPressed -> {
                val plantItem = _detailState.value.plantItem
                when (event.option) {
                    Options.HowToPlant -> if (plantItem != null) loadHowToPlant(plantItem)
                    Options.Reviews -> if (plantItem != null) loadReviews(plantItem)
                    Options.ContactUs -> if (plantItem != null) loadContactUs(plantItem)
                    Options.Shop -> loadAllShops(shops.value)
                }
            }
        }
    }

    ////////////////////////////////////////////////////////////////////////////////

    private fun loadHowToPlant(plantItem: PlantItem) {
        val careNeeds = plantItem.plant.howToPlant
        val data = listOf(
            "Watering" to (careNeeds?.watering ?: ""),
            "Fertilizing" to (careNeeds?.fertilization ?: ""),
            "Pruning" to (careNeeds?.pruning ?: ""),
            "Sunlight" to (careNeeds?.light ?: "")
        )
        _detailState.update { it.copy(howToPlantData = data) }
    }

    private fun loadReviews(plantItem: PlantItem) {
        _detailState.update { it.copy(reviews = plantItem.plant.reviews) }
    }

    private fun loadContactUs(plantItem: PlantItem) {
        _detailState.update { it.copy(shop = plantItem.shop) }
    }

    private fun loadAllShops(shops: List<ShopPlant>) {
        _detailState.update { it.copy(shops = shops) }
    }

    ///////////////////////////////////////////////////////////////////////////////

    private fun decrementPlantQuantity(plantId1: String, userId: String) {
        viewModelScope.launch {
            val newQuantity = (_detailState.value.itemQuantity - 1).coerceAtLeast(0)
            decrementQuantity(
                plantId = plantId1, userId = userId, newQuantity = newQuantity
            )
            _detailState.update { it.copy(itemQuantity = newQuantity) }
        }
    }

    private fun incrementPlantQuantity(plantId1: String, userId: String) {
        viewModelScope.launch {
            val newQuantity = _detailState.value.itemQuantity + 1
            incrementQuantity(
                plantId = plantId1, userId = userId, newQuantity = newQuantity
            )
            _detailState.update { it.copy(itemQuantity = newQuantity) }
        }
    }

    init {
        Log.d("habibaLogViewmodel", "init called")
        onEvent(DetailsEvents.Load)
    }

    private fun detailsScreenLoading() {
        val plantId: String? = savedStateHandle["plantId"]
        Log.d("habibaLogViewmodel", "plantId: $plantId")

        if (plantId != null) {
            _detailState.update { it.copy(isLoading = true) }

            viewModelScope.launch {
                try {
                    getPlantById(plantId).collect { plant ->
                        val currentState = _detailState.value

                        val selectedImage = if (currentState.selectedImageUrl.isNullOrEmpty()) {
                            plant.plant.image
                        } else {
                            currentState.selectedImageUrl
                        }

                        _detailState.update {
                            it.copy(
                                isLoading = false,
                                plantItem = plant,
                                selectedImageUrl = selectedImage
                            )
                        }
                    }

                    Log.d("habibaLogViewmodel", "plantItem: ${_detailState.value.plantItem}")
                } catch (e: Exception) {
                    _detailState.update {
                        it.copy(isLoading = false, error = e.message ?: "Unknown error")
                    }
                    Log.d("habibaLogViewmodelhere", "error: ${e.message}")
                }
            }
        } else {
            _detailState.update { it.copy(error = "plantId is missing") }
            Log.d("habibaLogViewmodel", "plantId is missing")
        }
    }
}
