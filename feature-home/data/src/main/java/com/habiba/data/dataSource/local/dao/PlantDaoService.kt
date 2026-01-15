package com.habiba.feature.home.data.dataSource.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.habiba.data.model.localData.entities.CareNeedsEntity
import com.habiba.data.model.localData.entities.HowToPlantEntity
import com.habiba.data.model.localData.entities.PlantEntity
import com.habiba.data.model.localData.entities.PotOptionEntity
import com.habiba.data.model.localData.entities.ProductEntity
import com.habiba.data.model.localData.entities.ReviewEntity
import com.habiba.data.model.localData.entities.ShopEntity
import com.habiba.data.model.localData.relations.ProductWithRefs
import kotlinx.coroutines.flow.Flow

@Dao
interface PlantDaoService {

    @Transaction
    @Query("SELECT * FROM products")
    fun getAllProducts(): Flow<List<ProductWithRefs>>

    @Transaction
    @Query("SELECT * FROM products WHERE plantId = :plantId")
    fun getProduct(plantId: String): Flow<ProductWithRefs?>

    @Upsert suspend fun upsertPlants(items: List<PlantEntity>)
    @Upsert suspend fun upsertCare(items: List<CareNeedsEntity>)
    @Upsert suspend fun upsertReviews(items: List<ReviewEntity>)
    @Upsert suspend fun upsertShops(items: List<ShopEntity>)
    @Upsert suspend fun upsertProducts(items: List<ProductEntity>)
    @Upsert suspend fun upsertPotOptions(items: List<PotOptionEntity>)
    @Upsert suspend fun up(items: List<HowToPlantEntity>)

    @Query("SELECT COUNT(*) FROM products")
    suspend fun countProducts(): Int

    @Query("DELETE FROM products WHERE productId NOT IN (:keepIds)")
    suspend fun deleteProductsExcept(keepIds: List<String?>)

    @Query("SELECT * FROM products")
    suspend fun getAllProductsOnce(): List<ProductEntity>

}
