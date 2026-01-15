package com.habiba.domain.useCases.homeUseCasesImplementation

import com.habiba.domain.repository.IPlantsLocalRepository
import com.habiba.domain.useCases.iHomeUseCases.IRefreshItemsUseCase

class RefreshAllPlantsUseCase(
    private val repo: IPlantsLocalRepository): IRefreshItemsUseCase {
    override suspend fun invoke() = repo.refreshAll()
}