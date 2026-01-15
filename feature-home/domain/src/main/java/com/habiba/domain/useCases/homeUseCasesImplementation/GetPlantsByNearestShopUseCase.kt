package com.habiba.domain.useCases.homeUseCasesImplementation

import com.habiba.domain.model.PlantItem
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantsByNearestShop
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

class GetPlantsByNearestShopUseCase : IGetPlantsByNearestShop {
    override fun invoke(
        list: List<PlantItem>,
        userLat: Double?,
        userLng: Double?
    ): List<PlantItem> {
        return if (userLat == null || userLng == null) list
        else {
            list.map { plant ->
                val distance = haversineKm(
                    userLat,
                    userLng,
                    plant.shop.location.lat ?: 0.0,
                    plant.shop.location.lng ?: 0.0
                )
                plant.distanceKm = distance.toInt().toDouble()
                plant
            }.sortedBy { it.distanceKm }
        }
    }

    private fun haversineKm(
        userLat: Double,
        userLng: Double,
        bLat: Double,
        bLng: Double
    ): Double {
        val dLat = Math.toRadians(bLat - userLat)
        val dLng = Math.toRadians(bLng - userLng)
        val lat1 = Math.toRadians(userLat)
        val lat2 = Math.toRadians(bLat)
        val h = sin(dLat / 2) * sin(dLat / 2) +
                cos(lat1) * cos(lat2) * sin(dLng / 2) * sin(dLng / 2)
        return 2 * 6371.0 * asin(sqrt(h))
    }
}
