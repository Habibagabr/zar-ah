package com.habiba.ui.wateringScreenViewModel

import com.habiba.domain.model.CaringData

data class CaringScreenState(
    val caringItems: List<CaringData> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)
