package com.habiba.domain.useCases.iDetailsUseCase

import com.habiba.domain.model.PlantItem
import kotlinx.coroutines.flow.Flow

interface IGetPlantById {
    suspend operator fun invoke(plantId: String): Flow<PlantItem>
}