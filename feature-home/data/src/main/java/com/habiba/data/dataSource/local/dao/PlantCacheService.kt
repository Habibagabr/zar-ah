package com.habiba.data.dataSource.local.dao

import com.habiba.data.model.localData.entities.CareNeedsEntity
import com.habiba.data.model.localData.entities.HowToPlantEntity
import com.habiba.data.model.localData.entities.PlantEntity
import com.habiba.data.model.localData.entities.PotOptionEntity
import com.habiba.data.model.localData.entities.ProductEntity
import com.habiba.data.model.localData.entities.ReviewEntity
import com.habiba.data.model.localData.entities.ShopEntity
import com.habiba.data.model.localData.relations.ProductWithRefs
import com.habiba.feature.home.data.dataSource.local.dao.PlantDaoService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PlantCacheService @Inject constructor(
    private val dao: PlantDaoService
) : IPlantCacheService {

    override fun getAllProducts(): Flow<List<ProductWithRefs>> = dao.getAllProducts()
    override fun getProduct(productId: String): Flow<ProductWithRefs?> = dao.getProduct(productId)

    override suspend fun upsertPlants(items: List<PlantEntity>) = dao.upsertPlants(items)
    override suspend fun upsertCare(items: List<CareNeedsEntity>) = dao.upsertCare(items)
    override suspend fun upsertReviews(items: List<ReviewEntity>) = dao.upsertReviews(items)
    override suspend fun upsertProducts(items: List<ProductEntity>) = dao.upsertProducts(items)
    override suspend fun upsertPotOptions(items: List<PotOptionEntity>) = dao.upsertPotOptions(items)
    override suspend fun upsertShops(items: List<ShopEntity>) = dao.upsertShops(items)
    override suspend fun countProducts(): Int = dao.countProducts()
    override suspend fun deleteProductsExcept(keepIds: List<String?>) = dao.deleteProductsExcept(keepIds)
    override suspend fun upsertHowToPlants(items: List<HowToPlantEntity>) {
        dao.up(items)
    }
}
