package com.example.practico3.ui.screens.detalle

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practico3.data.models.Lugar
import com.example.practico3.data.models.Viaje
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practico3.ui.viewmodels.DetalleViajeViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleViajeScreen(
    modifier: Modifier = Modifier,
    viaje: Viaje,
    onBackClick: () -> Unit = {},
    onLugarClick: (Lugar) -> Unit = {},
    onAgregarLugarClick: () -> Unit = {},
    viewModel: DetalleViajeViewModel = viewModel()
) {
    val lugares by viewModel.lugares.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(viaje.id) {
        viewModel.cargarLugaresDelViaje(viaje.id)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalles del Viaje") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF3A7BD5)),
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAgregarLugarClick,
                containerColor = Color(0xFF00D2FF)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar lugar", tint = Color.White)
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF3A7BD5), Color(0xFF00D2FF))
                    )
                )
                .padding(paddingValues)
        ) {
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
            ) {
                Text(
                    text = "Viaje:",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Por: @${viaje.usuario} | País: ${viaje.pais}",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                when {
                    isLoading -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = Color.White)
                        }
                    }
                    error != null -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = error ?: "Error desconocido", color = Color.White)
                        }
                    }
                    lugares.isEmpty() -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(
                                text = "No hay lugares agregados a este viaje.",
                                color = Color.White,
                            )
                        }
                    }
                    else -> {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(lugares) { lugar ->
                                LugarCard(
                                    lugar = lugar,
                                    onClick = { onLugarClick(lugar) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LugarCard(lugar: Lugar, onClick: () -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(lugar.nombre, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF3A7BD5))
            Text("Ciudad: ${lugar.ciudad}", color = Color.Gray)
            Spacer(Modifier.height(8.dp))
            if (lugar.descripcion.isNotBlank()) {
                Text(lugar.descripcion)
                Spacer(Modifier.height(8.dp))
            }
            Text("Cómo llegar: ${lugar.indicaciones}", fontSize = 14.sp, color = Color(0xFF4A4A4A))
            Spacer(Modifier.height(4.dp))
            Text("Duración: ${lugar.tiempoRecomendado} | Precio: ${lugar.precio}", color = Color.DarkGray, fontSize = 13.sp)
        }
    }
}
