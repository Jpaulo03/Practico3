package com.example.practico3.ui.screens.misviajes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import com.example.practico3.ui.viewmodels.CrearViajeViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearViajeScreen(
    modifier: Modifier = Modifier,
    viewModel: CrearViajeViewModel,
    usuarioActual: String,
    onBackClick: () -> Unit = {},
    onViajeCreado: (nuevoId: Int) -> Unit = {}
) {
    var nombreViaje by remember { mutableStateOf("") }
    var pais by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val viajeCreadoId by viewModel.viajeCreadoId.collectAsState()

    LaunchedEffect(viajeCreadoId) {
        viajeCreadoId?.let { id ->
            viewModel.resetCrearEstado()
            onViajeCreado(id)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Crear nuevo viaje ✈️") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = nombreViaje,
                onValueChange = { nombreViaje = it },
                label = { Text("Nombre del viaje") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = pais,
                onValueChange = { pais = it },
                label = { Text("País de destino") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (nombreViaje.isNotBlank() && pais.isNotBlank()) {
                        viewModel.crearViaje(
                            usuario = usuarioActual,
                            nombre = nombreViaje,
                            pais = pais
                        )
                    }
                },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                } else {
                    Text("Guardar viaje")
                }
            }
        }
    }
}
