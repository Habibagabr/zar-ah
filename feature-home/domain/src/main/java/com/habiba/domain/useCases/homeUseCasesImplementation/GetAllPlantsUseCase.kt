package com.habiba.domain.useCases.homeUseCasesImplementation

import com.habiba.domain.model.PlantItem
import com.habiba.domain.repository.IPlantsLocalRepository
import com.habiba.domain.useCases.iHomeUseCases.IGetAllPlantsUseCase
import jdk.internal.net.http.common.Log
import kotlinx.coroutines.flow.Flow

class GetAllPlantsUseCase (
    private val repository: IPlantsLocalRepository
): IGetAllPlantsUseCase {

    override  fun invoke(): Flow<List<PlantItem>> {
        return repository.observeAll()
    }
}