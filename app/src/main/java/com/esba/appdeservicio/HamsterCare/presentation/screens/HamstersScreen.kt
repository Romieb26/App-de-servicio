package com.esba.appdeservicio.HamsterCare.presentation.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import com.esba.appdeservicio.HamsterCare.presentation.components.HamsterCard
import com.esba.appdeservicio.HamsterCare.presentation.viewmodels.HamstersViewModel
@Composable
fun HamstersScreen(viewModel: HamstersViewModel) {

    val state by viewModel.uiState.collectAsState()

    val error = state.error
    val selectedHamster = state.selectedHamster

    when {
        state.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        error != null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = error)
            }
        }

        selectedHamster != null -> {
            HamsterDetailScreen(
                hamster = selectedHamster,
                onBack = { viewModel.onBack() }
            )
        }

        else -> {
            LazyColumn {
                items(state.hamsters) { hamster ->
                    HamsterCard(
                        hamster = hamster,
                        onClick = { viewModel.onHamsterClick(hamster) }
                    )
                }
            }
        }
    }
}
