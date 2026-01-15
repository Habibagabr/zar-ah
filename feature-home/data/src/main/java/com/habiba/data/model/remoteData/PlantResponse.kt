package com.habiba.data.model.remoteData

import com.google.gson.annotations.SerializedName


data class PlantResponse(
    @SerializedName("data")
    val data: List<Data?>,
    @SerializedName("meta")
    val meta: Meta?
)

