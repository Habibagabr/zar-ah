package com.habiba.ui.detailsViewModel

import com.habiba.domain.model.PlantItem
import com.habiba.domain.model.Review
import com.habiba.domain.model.Shop
import com.habiba.domain.model.ShopPlant

sealed class DetailsEvents {
    data object Load: DetailsEvents()
    data class IncrementQuantity(val plantId: String , val userId: String): DetailsEvents()
    data class DecrementQuantity(val plantId: String , val userId: String): DetailsEvents()
    data class ColorClicked(val imageUrl: String) : DetailsEvents()
    data class OptionPressed(val option: Options) : DetailsEvents()

}
data class DetailState(
    val isLoading : Boolean = true,
    val plantItem: PlantItem? = null,
    val error: String? = null,
    val itemQuantity: Int = 1,
    val selectedImageUrl: String? = null ,
    val howToPlantData: List<Pair<String, String>> = emptyList(),
    val reviews: List<Review> = emptyList(),
    val shop: Shop? = null,
    val shops: List<ShopPlant> = emptyList()
    )




sealed class Options(){
    data object HowToPlant : Options()
    data object Reviews : Options()
    data object ContactUs : Options()
    data object Shop : Options()


}

