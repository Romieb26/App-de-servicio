package com.esba.appdeservicio.HamsterCare.data.mapper

import com.esba.appdeservicio.HamsterCare.data.model.HamstersResponse
import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster

fun HamstersResponse.toDomain(): Hamster {
    return Hamster(
        name = name,
        diet = characteristics?.diet ?: "Desconocida",
        habitat = characteristics?.habitat ?: "Desconocido",
        lifespan = characteristics?.lifespan ?: "N/A",
        image = "https://picsum.photos/600/400?random=${name.hashCode()}"
    )
}

