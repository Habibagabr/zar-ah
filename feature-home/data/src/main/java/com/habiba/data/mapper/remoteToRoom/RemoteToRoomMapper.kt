package com.habiba.data.mapper.remoteToRoom

import android.util.Log
import com.habiba.data.model.localData.entities.*
import com.habiba.data.model.localData.relations.ProductWithRefs
import com.habiba.data.model.remoteData.*

data class DbPacket(
    val plant: PlantEntity,
    val care: CareNeedsEntity,
    val reviews: List<ReviewEntity>,
    val shop: ShopEntity,
    val product: ProductEntity,
    val potOptions: List<PotOptionEntity>,
    val howToPlant: HowToPlantEntity
)

private inline fun String?.nonBlankOrNull(): String? =
    this?.takeIf { it.isNotBlank() }

fun Data.toDbPacket(): DbPacket? {
    val p = plant ?: run {
        Log.w("MAP", "skip item: plant is null")
        return null
    }
    val s = shop ?: run {
        Log.w("MAP", "skip item: shop is null (plantId=${plant?.id})")
        return null
    }

    val plantId = p.id.nonBlankOrNull() ?: run {
        Log.w("MAP", "skip item: plant.id is null/blank")
        return null
    }
    val shopId = s.id.nonBlankOrNull() ?: run {
        Log.w("MAP", "skip item: shop.id is null/blank (plantId=$plantId)")
        return null
    }

    val productId = "${plantId}_${shopId}"

    val plantEntity = p.toEntity(plantId)
    val shopEntity  = s.toEntity(shopId)

    val careEntity = p.careNeeds?.toEntity(plantId)
        ?: defaultCareNeedsEntity(plantId)

    val reviewEntities = (p.reviews ?: emptyList())
        .mapNotNull { it?.toEntity(plantId) }

    val potOptionEntities = (potOptions ?: emptyList())
        .mapNotNull { it?.toEntity(productId) }

    val productEntity = ProductEntity(
        productId = productId,
        plantId = plantId,
        shopId = shopId,
        priceValue = price?.value ?: 0.0,
        priceCurrency = price?.currency.orEmpty(),
        distanceKm = this.distanceKm
    )

    Log.d("MAP", "OK map: productId=$productId name=${p.name} price=${price?.value} dist=$distanceKm")

    return DbPacket(
        plant = plantEntity,
        care = careEntity,
        reviews = reviewEntities,
        shop = shopEntity,
        product = productEntity,
        potOptions = potOptionEntities,
        howToPlant = p.howToPlant?.toEntity(plantId) ?: HowToPlantEntity(
            plantId = plantId,
            watering = p.howToPlant?.watering.orEmpty(),
            light = p.howToPlant?.light.orEmpty(),
            pruning = p.howToPlant?.pruning.orEmpty(),
            fertilization = p.howToPlant?.fertilization.orEmpty()
        )
    )
}

fun Plant.toEntity(plantId: String): PlantEntity {
    return PlantEntity(
        plantId = plantId,
        generalPlantId = generalPlantId.orEmpty(),
        name = name.orEmpty(),
        image = image.orEmpty(),
        thumbnail = thumbnail.orEmpty(),
        description = description.orEmpty(),
        categoryId = category?.id.orEmpty(),
        categoryName = category?.name.orEmpty(),
        popular = popular ?: false,
        randomNoteId = randomNoteId.orEmpty(),
        randomFact = randomFact.orEmpty(),
        randomImage = randomImage.orEmpty(),
        randomWikiLink = randomWikiLink.orEmpty()
    )
}

fun CareNeeds.toEntity(plantId: String): CareNeedsEntity {
    return CareNeedsEntity(
        plantId = plantId,
        humidityMin = humidity?.min ?: 0,
        humidityMax = humidity?.max ?: 0,
        humidityUnit = humidity?.unit.orEmpty(),
        tempMin = temperature?.min ?: 0,
        tempMax = temperature?.max ?: 0,
        tempUnit = temperature?.unit.orEmpty(),
        waterAmountMl = water?.amount ?: 0,
        waterUnit = water?.unit.orEmpty(),
        fertFrequencyDays = fertilization?.frequencyDays ?: 0,
        fertAmount = fertilization?.amount.orEmpty(),
        fertType = fertilization?.type.orEmpty(),
        waterFrequencyDays=water?.frequency?:7

    )
}

fun Review.toEntity(plantId: String): ReviewEntity? {
    val reviewId = id.nonBlankOrNull() ?: return null
    return ReviewEntity(
        plantId = plantId,
        reviewId = reviewId,
        userName = userName.orEmpty(),
        rating = rating ?: 0.0,
        comment = comment.orEmpty(),
        date = date.orEmpty()
    )
}

fun Shop.toEntity(shopId: String): ShopEntity {
    return ShopEntity(
        shopId = shopId,
        name = name.orEmpty(),
        googleMapsUrl = googleMapsUrl.orEmpty(),
        lat = location?.lat,
        lng = location?.lng,
        phoneNumber = phoneNumber.orEmpty(),
        email = email.orEmpty()
    )
}

fun PotOption.toEntity(productId: String): PotOptionEntity? {
    val potId = id.nonBlankOrNull() ?: return null
    return PotOptionEntity(
        productId = productId,
        potId = potId,
        colorId = color?.id.orEmpty(),
        colorHex = color?.hex.orEmpty(),
        image = image.orEmpty()
    )
}

fun HowToPlant.toEntity(plantId: String): HowToPlantEntity {
    return HowToPlantEntity(
        plantId = plantId,
        watering = watering.orEmpty(),
        light = light.orEmpty(),
        pruning = pruning.orEmpty(),
        fertilization = fertilization.orEmpty()
    )
}

fun defaultCareNeedsEntity(plantId: String) = CareNeedsEntity(
    plantId = plantId,
    humidityMin = 0, humidityMax = 0, humidityUnit = "%",
    tempMin = 0, tempMax = 0, tempUnit = "°C",
    waterAmountMl = 0, waterUnit = "ml", waterFrequencyDays = 7,
    fertFrequencyDays = 0, fertAmount = "", fertType = ""
)

fun defaultProductEntity() = ProductEntity(
    productId = "",
    plantId = "",
    shopId = "",
    priceValue = 0.0,
    priceCurrency = "",
    distanceKm = null
)

fun defaultPlantEntity() = PlantEntity(
    plantId = "",
    generalPlantId = "",
    name = "",
    image = "",
    thumbnail = "",
    description = "",
    categoryId = "",
    categoryName = "",
    popular = false,
    randomNoteId = "",
    randomFact = "",
    randomImage = "",
    randomWikiLink = ""
)

fun defaultProduct() = ProductWithRefs(
    product = defaultProductEntity(),
    plant = defaultPlantEntity(),
    shop = ShopEntity(
        shopId = "",
        name = "",
        googleMapsUrl = "",
        lat = null,
        lng = null,
        phoneNumber = "",
        email = null
    ),
    care = defaultCareNeedsEntity(""),
    reviews = emptyList(),
    potOptions = emptyList(),
    howToPlant = HowToPlantEntity(
        plantId = "",
        watering = "",
        light = "",
        pruning = "",
        fertilization = ""
    )
)
