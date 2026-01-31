package com.esba.appdeservicio.HamsterCare.data.mapper
import com.esba.appdeservicio.HamsterCare.data.model.HamstersResponse
import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster

fun HamstersResponse.toDomain(): Hamster {
    return Hamster(
        name = name,
        diet = diet,
        habitat = habitat,
        lifespan = lifespan,
        image  = image,
    )
}
