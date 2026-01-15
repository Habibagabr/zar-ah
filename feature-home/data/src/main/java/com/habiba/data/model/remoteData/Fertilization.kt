package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Fertilization(
    @SerializedName("amount")
    val amount: String?,
    @SerializedName("frequencyDays")
    val frequencyDays: Int?,
    @SerializedName("type")
    val type: String?
)