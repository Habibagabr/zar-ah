package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Color(
    @SerializedName("hex")
    val hex: String?,
    @SerializedName("id")
    val id: String?
)