package com.esba.appdeservicio.HamsterCare.domain.usecases

import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster
import com.esba.appdeservicio.HamsterCare.domain.repositories.HamstersRepository

class GetHamstersUseCase(
    private val repository: HamstersRepository
) {
    suspend operator fun invoke() : List<Hamster> {
        return repository.getHamsters()
}
}
