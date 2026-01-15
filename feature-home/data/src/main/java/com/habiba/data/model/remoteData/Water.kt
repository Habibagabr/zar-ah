package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Water(
    @SerializedName("amount")
    val amount: Int?,
    @SerializedName("unit")
    val unit: String?,
    @SerializedName("frequency")
    val frequency: Int?

)