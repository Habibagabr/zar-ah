package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class HowToPlant(
    @SerializedName("fertilization")
    val fertilization: String?,
    @SerializedName("light")
    val light: String?,
    @SerializedName("pruning")
    val pruning: String?,
    @SerializedName("watering")
    val watering: String?
)