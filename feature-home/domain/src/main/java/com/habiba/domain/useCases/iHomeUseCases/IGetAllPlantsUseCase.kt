package com.habiba.domain.useCases.iHomeUseCases

import com.habiba.domain.model.PlantItem
import kotlinx.coroutines.flow.Flow

interface IGetAllPlantsUseCase {
     operator fun invoke(): Flow<List<PlantItem>>
}