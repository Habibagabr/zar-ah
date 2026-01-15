package com.habiba.ui.detailsScreenUi.utilities

import com.habiba.domain.model.CareNeeds

data class CareNeedItem(
    var title: String,
    val value: String
)

fun CareNeeds.toList(): List<CareNeedItem> {
    return listOf(
        CareNeedItem("Humidity", "${humidity.min}-${humidity.max}${humidity.unit}"),
        CareNeedItem("Temperature", "${temperature.min}-${temperature.max}${temperature.unit}"),
        CareNeedItem("Water", "${water.amount} ${water.unit}"),
        CareNeedItem("Fertilization", "Every ${fertilization.frequencyDays} days, ${fertilization.amount} of ${fertilization.type}")
    )
}
