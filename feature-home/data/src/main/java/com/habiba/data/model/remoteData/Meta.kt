package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Meta(
    @SerializedName("count")
    val count: Int?,
    @SerializedName("total")
    val total: Int?
)