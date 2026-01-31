package com.esba.appdeservicio.HamsterCare.data.repositori
import com.esba.appdeservicio.HamsterCare.data.datasources.Kreb.remote.HamstersApi
import com.esba.appdeservicio.HamsterCare.data.mapper.toDomain
import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster
import com.esba.appdeservicio.HamsterCare.domain.repositories.HamstersRepository

class HamstersRepositoryImpl(
    private val api: HamstersApi
) : HamstersRepository {

    override suspend fun getHamsters(): List<Hamster> {
        return api.getHamsters().map { it.toDomain() }
    }
}

