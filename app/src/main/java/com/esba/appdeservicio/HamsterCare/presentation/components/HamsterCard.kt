package com.esba.appdeservicio.HamsterCare.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.esba.appdeservicio.HamsterCare.domain.entites.Hamster

@Composable
fun HamsterCard(hamster: Hamster) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column {
            Image(
                painter = rememberAsyncImagePainter(hamster.image),
                contentDescription = hamster.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(12.dp)) {
                Text(hamster.name, style = MaterialTheme.typography.titleMedium)
                Text("Dieta: ${hamster.diet}")
                Text("Hábitat: ${hamster.habitat}")
                Text("Vida: ${hamster.lifespan}")
            }
        }
    }
}
