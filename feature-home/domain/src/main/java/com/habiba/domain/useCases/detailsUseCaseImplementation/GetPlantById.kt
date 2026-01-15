package com.habiba.domain.useCases.detailsUseCaseImplementation

import com.habiba.domain.model.PlantItem
import com.habiba.domain.repository.IPlantsLocalRepository
import com.habiba.domain.useCases.iDetailsUseCase.IGetPlantById
import kotlinx.coroutines.flow.Flow

class GetPlantById(
    val repository: IPlantsLocalRepository
): IGetPlantById {
    override suspend fun invoke(plantId: String): Flow<PlantItem> {
        return repository.getPlantById(plantId)
    }
}