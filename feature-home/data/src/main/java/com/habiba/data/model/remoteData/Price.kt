package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Price(
    @SerializedName("currency")
    val currency: String?,
    @SerializedName("value")
    val value: Double?
)