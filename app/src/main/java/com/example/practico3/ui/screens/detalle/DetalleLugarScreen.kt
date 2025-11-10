package com.example.practico3.ui.screens.detalle

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.practico3.data.models.Lugar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleLugarScreen(
    modifier: Modifier = Modifier,
    lugar: Lugar,
    onBackClick: () -> Unit = {}
) {
    val scroll = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scroll)
    ) {
        TopAppBar(
            title = { Text(text = lugar.nombre) },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = lugar.imagenRes),
                contentDescription = "Imagen de ${lugar.nombre}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = lugar.nombre, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(text = lugar.ciudad, style = MaterialTheme.typography.titleMedium)

            if (lugar.descripcion.isNotBlank()) {
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Descripción", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(lugar.descripcion)
                    }
                }
            }

            if (lugar.indicaciones.isNotBlank()) {
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Cómo llegar", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(lugar.indicaciones)
                    }
                }
            }

            if (lugar.tiempoRecomendado.isNotBlank() || lugar.precio.isNotBlank()) {
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        if (lugar.tiempoRecomendado.isNotBlank()) {
                            Text("Tiempo recomendado: ${lugar.tiempoRecomendado}")
                        }
                        if (lugar.precio.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Precio estimado: ${lugar.precio}")
                        }
                    }
                }
            }
        }
    }
}
