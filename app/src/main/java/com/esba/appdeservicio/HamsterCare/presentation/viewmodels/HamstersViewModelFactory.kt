package com.esba.appdeservicio.HamsterCare.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.esba.appdeservicio.HamsterCare.domain.usecases.GetHamstersUseCase

class HamstersViewModelFactory(
    private val getHamstersUseCase: GetHamstersUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HamstersViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HamstersViewModel(getHamstersUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
