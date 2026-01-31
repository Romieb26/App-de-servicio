package com.esba.appdeservicio.HamsterCare.presentation.screens
import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster

data class HamstersUiState(
    val isLoading: Boolean = false,
    val hamsters: List<Hamster> = emptyList(),
    val selectedHamster: Hamster? = null,
    val error: String? = null
)

