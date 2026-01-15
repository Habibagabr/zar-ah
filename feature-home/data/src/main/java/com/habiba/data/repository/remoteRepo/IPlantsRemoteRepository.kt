package com.habiba.data.repository.remoteRepo

import com.habiba.data.model.remoteData.PlantResponse

interface IPlantsRemoteRepository {
    suspend fun getPlants(): PlantResponse
}