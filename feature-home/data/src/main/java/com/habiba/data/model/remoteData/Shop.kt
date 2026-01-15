package com.habiba.data.model.remoteData

import com.google.gson.annotations.SerializedName


data class Shop(
    @SerializedName("googleMapsUrl")
    val googleMapsUrl: String?,
    @SerializedName("id")
    val id: String?,
    @SerializedName("location")
    val location: Location?,
    @SerializedName("name")
    val name: String?,
    @SerializedName("phoneNumber")
    val phoneNumber: String?,
    @SerializedName("email")
    val email: String?


)