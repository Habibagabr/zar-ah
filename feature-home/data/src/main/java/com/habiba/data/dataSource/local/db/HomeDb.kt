package com.habiba.data.dataSource.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.habiba.data.model.localData.entities.CareNeedsEntity
import com.habiba.data.model.localData.entities.HowToPlantEntity
import com.habiba.data.model.localData.entities.PlantEntity
import com.habiba.data.model.localData.entities.PotOptionEntity
import com.habiba.data.model.localData.entities.ProductEntity
import com.habiba.data.model.localData.entities.ReviewEntity
import com.habiba.data.model.localData.entities.ShopEntity
import com.habiba.feature.home.data.dataSource.local.dao.PlantDaoService

@Database(
    entities = [
        PlantEntity::class,
        ProductEntity::class,
        CareNeedsEntity::class,
        ShopEntity::class,
        PotOptionEntity::class,
        ReviewEntity::class,
        HowToPlantEntity::class
    ],
    version = 6,
    exportSchema = false
)
abstract class HomeDb : RoomDatabase() {
    abstract fun plantDaoService(): PlantDaoService
}
