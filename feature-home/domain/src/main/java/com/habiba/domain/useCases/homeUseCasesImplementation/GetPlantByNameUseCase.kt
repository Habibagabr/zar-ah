package com.habiba.domain.useCases.homeUseCasesImplementation

import com.habiba.domain.model.PlantItem
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantByNameUseCase

class GetPlantByNameUseCase: IGetPlantByNameUseCase {
    override fun invoke(
        list: List<PlantItem>,
        query: String
    ): List<PlantItem> {
        if (query.isBlank()) list
        return list.filter { it.plant.name.contains(query, ignoreCase = true) }

    }

}