package com.habiba.domain.useCases.iHomeUseCases

import com.habiba.domain.model.PlantItem

interface IGetPlantsByCategoryUseCase {
    operator fun invoke(list: List<PlantItem>, categoryId: String?): List<PlantItem>

}