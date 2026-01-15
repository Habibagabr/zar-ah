package com.habiba.data.model.localData.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.habiba.data.model.localData.entities.CareNeedsEntity
import com.habiba.data.model.localData.entities.HowToPlantEntity
import com.habiba.data.model.localData.entities.PlantEntity
import com.habiba.data.model.localData.entities.PotOptionEntity
import com.habiba.data.model.localData.entities.ProductEntity
import com.habiba.data.model.localData.entities.ReviewEntity
import com.habiba.data.model.localData.entities.ShopEntity


// work as a collected data type

data class ProductWithRefs(
    //like constructing another table called product from product entity
    @Embedded val product: ProductEntity,

    @Relation(parentColumn = "plantId", entityColumn = "plantId")
    val plant: PlantEntity,
    @Relation(parentColumn = "plantId", entityColumn = "plantId")
    val care: CareNeedsEntity,
    @Relation(parentColumn = "plantId", entityColumn = "plantId")
    val reviews: List<ReviewEntity>,
    @Relation(parentColumn = "shopId", entityColumn = "shopId")
    val shop: ShopEntity,
    @Relation(parentColumn = "productId", entityColumn = "productId")
    val potOptions: List<PotOptionEntity>,
    @Relation(parentColumn = "plantId", entityColumn = "plantId")
    val howToPlant: HowToPlantEntity
)
