package com.esba.appdeservicio.HamsterCare.presentation.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.esba.appdeservicio.HamsterCare.presentation.components.HamsterCard
import com.esba.appdeservicio.HamsterCare.presentation.viewmodels.HamstersViewModel

@Composable
fun HamstersScreen(viewModel: HamstersViewModel) {

    val state by viewModel.uiState.collectAsState()

    when {
        state.isLoading -> {
            CircularProgressIndicator(modifier = Modifier)
        }

        state.error != null -> {
            Text(text = state.error ?: "Error")
        }

        else -> {
            LazyColumn {
                items(state.hamsters) { hamster ->
                    HamsterCard(hamster)
                }
            }
        }
    }
}

