package com.esba.appdeservicio.HamsterCare.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster
import com.esba.appdeservicio.HamsterCare.domain.usecases.GetHamstersUseCase
import com.esba.appdeservicio.HamsterCare.presentation.screens.HamstersUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HamstersViewModel(
    private val getHamstersUseCase: GetHamstersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HamstersUiState())
    val uiState: StateFlow<HamstersUiState> = _uiState

    init {
        loadHamsters()
    }

    private fun loadHamsters() {
        viewModelScope.launch {
            _uiState.value = HamstersUiState(isLoading = true)
            try {
                val hamsters = listOf(
                    Hamster(
                        name = "Hamster test",
                        diet = "Seeds",
                        habitat = "Cage",
                        lifespan = "2 years",
                        image = ""
                    )
                )
                _uiState.value = HamstersUiState(hamsters = hamsters)
            } catch (e: Exception) {
                _uiState.value = HamstersUiState(error = e.message)
            }
        }
    }
}
