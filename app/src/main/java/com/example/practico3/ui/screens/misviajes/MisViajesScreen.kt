package com.example.practico3.ui.screens.misviajes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practico3.data.models.Viaje
import com.example.practico3.ui.viewmodels.MisViajesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MisViajesScreen(
    usuarioActual: String,
    onBackClick: () -> Unit,
    onViajeClick: (Viaje) -> Unit,
    onCrearViajeClick: () -> Unit,
    viewModel: MisViajesViewModel
) {
    val viajesUsuario by viewModel.viajesUsuario.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(usuarioActual) {
        if (usuarioActual.isNotEmpty()) {
            viewModel.cargarViajesUsuario(usuarioActual)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis viajes de @$usuarioActual") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF3A7BD5))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onCrearViajeClick,
                containerColor = Color(0xFF00D2FF)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar viaje", tint = Color.White)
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
            when {
                isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.White)
                    }
                }
                error != null -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(error ?: "Error desconocido", color = Color.White)
                    }
                }
                viajesUsuario.isEmpty() -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Aún no tienes viajes creados.", color = Color.White)
                    }
                }
                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(viajesUsuario) { viaje ->
                            ViajeUsuarioCard(viaje = viaje, onClick = { onViajeClick(viaje) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ViajeUsuarioCard(viaje: Viaje, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = viaje.nombreViaje, fontSize = 20.sp, color = Color(0xFF3A7BD5))
            Text(text = viaje.pais, fontSize = 16.sp, color = Color.Gray)
        }
    }
}
