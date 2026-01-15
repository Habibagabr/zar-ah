package com.habiba.domain.useCases.iHomeUseCases

import com.habiba.domain.model.PlantItem

interface IGetPlantByNameUseCase {
    operator fun invoke(list: List<PlantItem>, query: String): List<PlantItem>
}