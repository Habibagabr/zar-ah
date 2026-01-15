package com.habiba.ui.shopsList

import com.habiba.domain.model.Shop
import com.habiba.domain.model.ShopPlant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object SharedShopsState {
    private val _shops = MutableStateFlow<List<ShopPlant>>(emptyList())
    val shops: StateFlow<List<ShopPlant>> = _shops.asStateFlow()

    fun setShops(newShops: List<ShopPlant>) {
        _shops.value = newShops
    }
}
