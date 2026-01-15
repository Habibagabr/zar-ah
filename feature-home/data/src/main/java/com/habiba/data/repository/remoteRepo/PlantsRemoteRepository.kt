package com.habiba.data.repository.remoteRepo

import android.util.Log
import com.habiba.data.dataSource.remote.service.IPlantRemoteService
import com.habiba.data.model.remoteData.PlantResponse
import javax.inject.Inject

class PlantsRemoteRepository @Inject constructor(
    private val plantService: IPlantRemoteService
): IPlantsRemoteRepository {
    override suspend fun getPlants(): PlantResponse {
        val res = plantService.getPlants()
        Log.d("RemoteRepo", "remote size=${res.data.size}")
        return res
    }
}

