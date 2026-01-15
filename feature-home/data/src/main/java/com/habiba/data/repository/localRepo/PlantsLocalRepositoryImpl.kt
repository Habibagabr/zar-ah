package com.habiba.data.repository.localRepo

import android.util.Log
import androidx.room.withTransaction
import com.habiba.data.dataSource.local.dao.IPlantCacheService
import com.habiba.data.dataSource.local.db.HomeDb
import com.habiba.data.mapper.remoteToRoom.DbPacket
import com.habiba.data.mapper.remoteToRoom.toDbPacket
import com.habiba.data.mapper.roomToDomain.toDomain
import com.habiba.data.repository.remoteRepo.IPlantsRemoteRepository
import com.habiba.domain.model.PlantItem
import com.habiba.domain.repository.IPlantsLocalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class PlantsLocalRepositoryImpl @Inject constructor(
    private val service: IPlantsRemoteRepository,
    private val db: HomeDb,
    private val cache: IPlantCacheService
) : IPlantsLocalRepository {

    override suspend fun refreshAll() {
        val response = service.getPlants()

        val packets: List<DbPacket> = response.data.mapNotNull { it?.toDbPacket() }

        val products = packets.map { it.product }
        val plants = packets.map { it.plant }
        val care = packets.map { it.care }
        val shops = packets.map { it.shop }.distinctBy { it.shopId }
        val potOptions = packets.flatMap { it.potOptions }
        val reviews = packets.flatMap { it.reviews }
        val keepIds = products.map { it.productId }




        db.withTransaction {
            cache.upsertShops(shops)
            cache.upsertPlants(plants)
            cache.upsertCare(care)
            cache.upsertProducts(products)
            cache.upsertPotOptions(potOptions)
            cache.upsertReviews(reviews)
            cache.upsertHowToPlants(packets.map { it.howToPlant })

            if (keepIds.isNotEmpty()) cache.deleteProductsExcept(keepIds)

        }
    }

    override fun getPlantById(plantId: String): Flow<PlantItem> {
        return cache.getProduct(plantId).map { entity ->
            if (entity == null) {
                Log.d("habibaCheckDB", "No product found for plantId=$plantId")
                throw IllegalStateException("No product found for id=$plantId")
            }

            Log.d(
                "habibaCheckDB",
                "Mapped entity: productId=${entity.product.productId}, plantId=${entity.product.plantId}, shopId=${entity.product.shopId}"
            )

            entity.toDomain()
        }
    }

    override fun observeAll(): Flow<List<PlantItem>> =
        cache.getAllProducts().map { list ->
            list.map { it.toDomain() } }

    override suspend fun isCacheEmpty(): Boolean = cache.countProducts() == 0
}
