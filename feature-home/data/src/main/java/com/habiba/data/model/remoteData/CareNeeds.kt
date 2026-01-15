package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class CareNeeds(
    @SerializedName("fertilization")
    val fertilization: Fertilization?,
    @SerializedName("humidity")
    val humidity: Humidity?,
    @SerializedName("temperature")
    val temperature: Temperature?,
    @SerializedName("water")
    val water: Water?
)