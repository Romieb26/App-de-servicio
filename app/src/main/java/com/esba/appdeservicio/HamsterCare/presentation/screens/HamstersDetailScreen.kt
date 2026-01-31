package com.esba.appdeservicio.HamsterCare.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster

@Composable
fun HamsterDetailScreen(
    hamster: Hamster,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(onClick = onBack) {
            Text("⬅ Volver")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(hamster.name, style = MaterialTheme.typography.headlineMedium)
        Text("🥕 Dieta: ${hamster.diet}")
        Text("🏠 Hábitat: ${hamster.habitat}")
        Text("⏳ Vida: ${hamster.lifespan}")
    }
}
