package com.habiba.domain.repository

import com.habiba.domain.model.PlantItem
import kotlinx.coroutines.flow.Flow

interface IPlantsLocalRepository {
    suspend fun refreshAll()
    fun getPlantById(plantId:String):Flow<PlantItem>
    fun observeAll(): Flow<List<PlantItem>>
    suspend fun isCacheEmpty(): Boolean
}
