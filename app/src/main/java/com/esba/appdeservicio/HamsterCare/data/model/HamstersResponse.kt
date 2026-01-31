package com.esba.appdeservicio.HamsterCare.data.model

import com.google.gson.annotations.SerializedName


data class HamstersResponse(
    @SerializedName("name")
    val name: String,

    @SerializedName("characteristics")
    val characteristics: Characteristics?
)

data class Characteristics(
    @SerializedName("diet")
    val diet: String?,

    @SerializedName("habitat")
    val habitat: String?,

    @SerializedName("lifespan")
    val lifespan: String?
)

