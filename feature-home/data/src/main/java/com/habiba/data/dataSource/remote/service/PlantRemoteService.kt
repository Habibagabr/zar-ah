package com.habiba.data.dataSource.remote.service

import com.habiba.data.model.remoteData.PlantResponse
import retrofit2.http.GET

interface PlantRemoteService {
    @GET(ApiConstants.PLANTS)
    suspend fun getPlants(): PlantResponse

}