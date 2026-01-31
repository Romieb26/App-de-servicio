package com.esba.appdeservicio.HamsterCare.data.model

import com.google.gson.annotations.SerializedName

data class HamstersResponse(
    @SerializedName("name") val name: String,
    @SerializedName("diet") val diet: String,
    @SerializedName("habitat") val habitat: String,
    @SerializedName("lifespan") val lifespan: String,
    @SerializedName("image_link") val image: String
)


