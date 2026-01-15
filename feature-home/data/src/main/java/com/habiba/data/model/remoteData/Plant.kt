package com.habiba.data.model.remoteData


import com.google.gson.annotations.SerializedName

data class Plant(
    @SerializedName("careNeeds")
    val careNeeds: CareNeeds?,
    @SerializedName("category")
    val category: Category?,
    @SerializedName("description")
    val description: String?,
    @SerializedName("generalPlantId")
    val generalPlantId: String?,
    @SerializedName("howToPlant")
    val howToPlant: HowToPlant?,
    @SerializedName("id")
    val id: String?,
    @SerializedName("image")
    val image: String?,
    @SerializedName("name")
    val name: String?,
    @SerializedName("popular")
    val popular: Boolean?,
    @SerializedName("reviews")
    val reviews: List<Review?>?,
    @SerializedName("thumbnail")
    val thumbnail: String?,
    @SerializedName("randomNoteId")
    val randomNoteId: String?,
    @SerializedName("randomFact")
    val randomFact: String?,
    @SerializedName("randomImage")
    val randomImage: String?,
    @SerializedName("randomWikiLink")
    val randomWikiLink: String?

)

