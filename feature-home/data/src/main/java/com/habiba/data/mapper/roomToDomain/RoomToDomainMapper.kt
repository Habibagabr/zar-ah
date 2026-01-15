package com.habiba.data.mapper.roomToDomain

import com.habiba.data.model.localData.relations.ProductWithRefs
import com.habiba.domain.model.*

fun ProductWithRefs.toDomain(): PlantItem =
    PlantItem(
        productId = product.productId,
        price = Price(product.priceValue ?: 0.0, product.priceCurrency ?: ""),
        distanceKm = product.distanceKm ?: 0.0,

        plant = Plant(
            id = plant.plantId,
            generalPlantId = plant.generalPlantId,
            name = plant.name,
            image = plant.image,
            thumbnail = plant.thumbnail,
            description = plant.description,
            category = Category(plant.categoryId, plant.categoryName),
            popular = plant.popular,
            careNeeds = CareNeeds(
                humidity = Humidity(care.humidityMin, care.humidityMax, care.humidityUnit),
                temperature = Temperature(care.tempMin, care.tempMax, care.tempUnit),
                water = Water(care.waterAmountMl, care.waterUnit , care.waterFrequencyDays),
                fertilization = Fertilization(care.fertFrequencyDays, care.fertAmount, care.fertType)
            ),
            howToPlant = HowToPlant(
                watering = howToPlant.watering,
                light = howToPlant.light,
                pruning = howToPlant.pruning,
                fertilization =howToPlant.fertilization

            ),
            reviews = reviews.map { Review(it.reviewId, it.userName, it.rating, it.comment, it.date)},
            randomNoteId = plant.randomNoteId,
            randomFact = plant.randomFact,
            randomImage = plant.randomImage,
            randomWikiLink = plant.randomWikiLink
        ),

        shop = Shop(
            id = shop.shopId,
            name = shop.name,
            googleMapsUrl = shop.googleMapsUrl,
            location = Location(shop.lat, shop.lng),
            phoneNumber = shop.phoneNumber,
            email = shop.email
        ),

        potOptions = potOptions.map {
            PotOption(
                id = it.potId,
                color = it.colorHex,
                image = it.image
            )
        }
    )
