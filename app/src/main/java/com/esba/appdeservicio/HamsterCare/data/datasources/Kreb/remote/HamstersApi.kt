package com.esba.appdeservicio.HamsterCare.data.datasources.Kreb.remote

import com.esba.appdeservicio.HamsterCare.utils.Constants
import com.esba.appdeservicio.HamsterCare.data.model.HamstersResponse
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface HamstersApi {
     @Headers(
        "X-Api-Key: ${Constants.API_KEY}"
    )
    @GET("v1/animals")
    suspend fun getHamsters(
        @Query("name") name: String = "hamster"
    ): List<HamstersResponse>
}
