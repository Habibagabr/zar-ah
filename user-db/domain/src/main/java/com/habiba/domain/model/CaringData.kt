package com.habiba.domain.model

data class CaringData(
    val userId: String,
    val plantId: String,
    val plantName: String,
    val plantImage: String,

    val wateringAmount: Int,
    val wateringUnit: String,
    val wateringFrequencyDays: Int,
    val lastWateredDate: Long? = null,

    val fertAmount: String? = null,
    val fertFrequencyDays: Int? = null,
    val fertUnit: String? = null,

    val humidity: String? = null
)
