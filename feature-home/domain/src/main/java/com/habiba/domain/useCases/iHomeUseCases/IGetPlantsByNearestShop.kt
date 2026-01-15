package com.habiba.domain.useCases.iHomeUseCases

import com.habiba.domain.model.PlantItem

interface IGetPlantsByNearestShop {
    operator fun invoke(list: List<PlantItem>, userLat: Double?, userLng: Double?): List<PlantItem>

}