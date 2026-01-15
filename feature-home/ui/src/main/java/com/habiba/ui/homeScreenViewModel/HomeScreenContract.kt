package com.habiba.ui.homeScreenViewModel

import com.habiba.domain.model.PlantItem
import com.habiba.domain.model.Shop
import com.habiba.domain.model.UserData

sealed class HomeEvents {
    data object Load : HomeEvents()
    data class CategoryPressed(val categoryPressed: String?) : HomeEvents()
    data class CategoricalPlantPressed(val plantItem: PlantItem) : HomeEvents()
    data class AddToCart(val plantItem: PlantItem) : HomeEvents()
    data class SearchPressed(val plantName: String) : HomeEvents()
    data class LocationPermissionGranted(val Lat: Double?, val Lng: Double?) : HomeEvents()
}

data class HomeState(
    val rawItems: List<PlantItem> = emptyList(),
    val nearestItems: List<PlantItem> = emptyList(),
    val categoricalItems: List<PlantItem> = emptyList(),
    val searchItems: List<PlantItem> = emptyList(),
    val randomItem: PlantItem? = null,
    val isLoading: Boolean = true,
    val isSearching: Boolean = false,
    val query: String = "",
    val selectedCategoryId: String? = "Flowering",
    val categoryList: List<String> = emptyList(),
    val userLat: Double? = null,
    val userLng: Double? = null,
    val error: String? = null,
    val selectedShops: List<Shop> = emptyList(),
    val userData: UserData? = null,
)


