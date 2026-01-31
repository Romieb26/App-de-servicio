package com.esba.appdeservicio.HamsterCare.domain.repositories

import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster

interface HamstersRepository {
    suspend fun getHamsters(): List<Hamster>
}

