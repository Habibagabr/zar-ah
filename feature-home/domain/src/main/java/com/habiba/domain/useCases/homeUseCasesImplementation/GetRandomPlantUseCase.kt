package com.habiba.domain.useCases.homeUseCasesImplementation

import com.habiba.domain.model.PlantItem
import com.habiba.domain.useCases.iHomeUseCases.IGetRandomPlantUseCase

class GetRandomPlantUseCase: IGetRandomPlantUseCase {
    override fun invoke(list: List<PlantItem>): PlantItem? {
            val randomUniqueId = list
                .distinctBy { it.plant.randomNoteId }
                .randomOrNull()
                ?.plant
                ?.randomNoteId

            return randomUniqueId?.let { id ->
                list.firstOrNull { it.plant.randomNoteId == id }
            }
        }

    }
