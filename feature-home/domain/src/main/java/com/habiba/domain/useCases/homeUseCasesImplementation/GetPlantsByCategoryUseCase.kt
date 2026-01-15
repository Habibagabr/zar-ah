package com.habiba.domain.useCases.homeUseCasesImplementation

import com.habiba.domain.model.PlantItem
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantsByCategoryUseCase

class GetPlantsByCategoryUseCase : IGetPlantsByCategoryUseCase {
    override fun invoke(
        list: List<PlantItem>,
        categoryId: String?
    ): List<PlantItem> {
        if (categoryId == null) return list
        return list.filter { it.plant.category.name == categoryId }.distinctBy { it.plant.generalPlantId }
    }

}

