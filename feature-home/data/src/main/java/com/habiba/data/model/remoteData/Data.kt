package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Data(
    @SerializedName("distanceKm")
    val distanceKm: Double?,
    @SerializedName("plant")
    val plant: Plant?,
    @SerializedName("potOptions")
    val potOptions: List<PotOption?>?,
    @SerializedName("price")
    val price: Price?,
    @SerializedName("shop")
    val shop: Shop?
)