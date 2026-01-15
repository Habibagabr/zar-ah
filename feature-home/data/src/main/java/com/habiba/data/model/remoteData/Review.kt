package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Review(
    @SerializedName("comment")
    val comment: String?,
    @SerializedName("date")
    val date: String?,
    @SerializedName("id")
    val id: String?,
    @SerializedName("rating")
    val rating: Double?,
    @SerializedName("userName")
    val userName: String?
)