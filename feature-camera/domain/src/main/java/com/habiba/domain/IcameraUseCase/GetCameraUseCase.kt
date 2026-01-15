package com.habiba.domain.IcameraUseCase

import com.habiba.domain.useCases.iHomeUseCases.IGetAllPlantsUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class GetCameraPlantsUseCase (
    private val getAllPlantsUseCase: IGetAllPlantsUseCase
) : IGetCameraUseCase {
    override operator fun invoke(): Flow<List<String>> {
        return getAllPlantsUseCase().map { plants ->
            plants.flatMap { plant ->
                val potImages = plant.potOptions.map { pot ->
                    pot.image
                }
               potImages
            }
        }
    }
}
