package com.example.practico3.ui.screens.lista

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practico3.data.models.Viaje
import com.example.practico3.ui.viewmodels.ListaViajesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaViajesScreen(
    modifier: Modifier = Modifier,
    usuarioActual: String,
    onVolverLogin: () -> Unit,
    onViajeClick: (Viaje) -> Unit,
    onMisViajesClick: () -> Unit,
    onCrearViajeClick: () -> Unit,
    viewModel: ListaViajesViewModel
) {
    val viajes by viewModel.viajes.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarTodosLosViajes()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Viajes") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF3A7BD5)),
                actions = {
                    IconButton(onClick = onMisViajesClick) {
                        Icon(Icons.Filled.Person, contentDescription = "Mis viajes", tint = Color.White)
                    }
                    IconButton(onClick = onVolverLogin) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Cerrar sesión", tint = Color.White)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onCrearViajeClick,
                containerColor = Color(0xFF00D2FF)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Crear viaje", tint = Color.White)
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
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.White)
                    }
                }

                error != null -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = error ?: "Error desconocido", color = Color.White)
                    }
                }

                viajes.isEmpty() -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "No hay viajes disponibles",
                            color = Color.White,
                            fontSize = 18.sp
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(viajes) { viaje ->
                            ViajeCard(
                                viaje = viaje,
                                onClick = { onViajeClick(viaje) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ViajeCard(viaje: Viaje, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = viaje.nombreViaje,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3A7BD5)
            )
            Text(
                text = "País: ${viaje.pais}",
                fontSize = 16.sp,
                color = Color.Gray
            )
            Text(
                text = "Usuario: @${viaje.usuario}",
                fontSize = 14.sp,
                color = Color(0xFF4A4A4A)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3A7BD5))
            ) {
                Text("Ver detalles", color = Color.White)
            }
        }
    }
}
