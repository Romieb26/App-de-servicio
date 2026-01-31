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
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            try {
                val hamsters = getHamstersUseCase() // 🔥 API REAL

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    hamsters = hamsters
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.localizedMessage ?: "Error al cargar hamsters"
                )
            }
        }
    }

    fun onHamsterClick(hamster: Hamster) {
        _uiState.value = _uiState.value.copy(
            selectedHamster = hamster
        )
    }

    fun onBack() {
        _uiState.value = _uiState.value.copy(
            selectedHamster = null
        )
    }
}
