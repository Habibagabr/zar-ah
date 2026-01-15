package com.habiba.data.dataSource.local.dao

import com.habiba.data.model.localData.entities.CareNeedsEntity
import com.habiba.data.model.localData.entities.HowToPlantEntity
import com.habiba.data.model.localData.entities.PlantEntity
import com.habiba.data.model.localData.entities.PotOptionEntity
import com.habiba.data.model.localData.entities.ProductEntity
import com.habiba.data.model.localData.entities.ReviewEntity
import com.habiba.data.model.localData.entities.ShopEntity
import com.habiba.data.model.localData.relations.ProductWithRefs
import com.habiba.domain.model.PlantItem
import kotlinx.coroutines.flow.Flow

interface IPlantCacheService {
    fun getAllProducts(): Flow<List<ProductWithRefs>>
    fun getProduct(productId: String): Flow<ProductWithRefs?>
    suspend fun upsertPlants(items: List<PlantEntity>)
    suspend fun upsertCare(items: List<CareNeedsEntity>)
    suspend fun upsertReviews(items: List<ReviewEntity>)
    suspend fun upsertProducts(items: List<ProductEntity>)
    suspend fun upsertPotOptions(items: List<PotOptionEntity>)
    suspend fun upsertShops(items: List<ShopEntity>)
    suspend fun countProducts(): Int
    suspend fun deleteProductsExcept(keepIds: List<String?>)
    suspend fun upsertHowToPlants(items: List<HowToPlantEntity>)
}
