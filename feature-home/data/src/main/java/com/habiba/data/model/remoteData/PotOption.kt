package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class PotOption(
    @SerializedName("color")
    val color: Color?,
    @SerializedName("id")
    val id: String?,
    @SerializedName("image")
    val image: String?
)