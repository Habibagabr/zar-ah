package com.habiba.data.dataSource.remote.service

import com.habiba.data.model.remoteData.PlantResponse

interface IPlantRemoteService {
    suspend fun getPlants(): PlantResponse
}