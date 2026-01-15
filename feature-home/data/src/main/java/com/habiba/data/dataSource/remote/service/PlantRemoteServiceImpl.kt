package com.habiba.data.dataSource.remote.service

import android.util.Log
import com.habiba.data.model.remoteData.PlantResponse
import javax.inject.Inject

class PlantRemoteServiceImpl @Inject constructor(
    private val api: PlantRemoteService
) : IPlantRemoteService {
    override suspend fun getPlants(): PlantResponse {
        val response = api.getPlants()
        Log.d("dataObserver", "refreshAll: ${response.data.size}")
       return response
    }

}
