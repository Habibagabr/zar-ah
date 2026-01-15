package com.habiba.domain.model


data class PlantItem(
    val productId: String?,
    val price: Price,
    var distanceKm: Double,
    val plant: Plant,
    val shop: Shop,
    val potOptions: List<PotOption>,
    var isInCart: Boolean = false,
    var quantityInTheCart : Int = 0,
    val colorInTheCart : String = ""


)

data class Price(val value: Double, val currency: String)

data class Plant(
    val id: String,
    val generalPlantId: String,
    val name: String,
    val image: String,
    val thumbnail: String,
    val description: String,
    val category: Category,
    val popular: Boolean,
    val careNeeds: CareNeeds,
    val howToPlant: HowToPlant?,
    val reviews: List<Review>,
    val randomNoteId: String,
    val randomFact: String,
    val randomImage: String,
    val randomWikiLink: String
)

data class Category(val id: String, val name: String)

data class CareNeeds(
    val humidity: Humidity,
    val temperature: Temperature,
    val water: Water,
    val fertilization: Fertilization
)

data class Humidity(val min: Int, val max: Int, val unit: String)
data class Temperature(val min: Int, val max: Int, val unit: String)
data class Water(val amount: Int, val unit: String , val frequency: Int)
data class Fertilization(val frequencyDays: Int, val amount: String, val type: String)

data class HowToPlant(val watering: String, val light: String, val pruning: String, val fertilization: String)

data class Review(val id: String, val userName: String, val rating: Double, val comment: String, val date: String)

data class Shop(val id: String, val name: String, val googleMapsUrl: String, val location: Location, val phoneNumber: String?, val email: String?)
data class ShopPlant(val shop: Shop , val plant: Plant , val potOption: List<PotOption> , val plantPrice: Price , val distanceInKm : Double )
data class Location(val lat: Double?, val lng: Double?)

data class PotOption(val id: String, val color: String, val image: String)
data class Color(val id: String, val hex: String)
