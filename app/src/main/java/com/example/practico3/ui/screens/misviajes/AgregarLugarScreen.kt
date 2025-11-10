package com.example.practico3.ui.screens.misviajes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practico3.ui.viewmodels.AgregarLugarViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarLugarScreen(
    modifier: Modifier = Modifier,
    viajeId: Int = 0,
    nombreViaje: String = "",
    onBackClick: () -> Unit = {},
    onLugarAgregado: (nuevoLugarId: Int?) -> Unit = {},
    viewModel: AgregarLugarViewModel = viewModel()
) {
    var nombre by remember { mutableStateOf("") }
    var ciudad by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var indicaciones by remember { mutableStateOf("") }
    var tiempo by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsState()
    val lugarCreado by viewModel.lugarCreado.collectAsState()

    LaunchedEffect(lugarCreado) {
        lugarCreado?.let { created ->
            onLugarAgregado(created.id.takeIf { it > 0 })
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar lugar a: $nombreViaje") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del lugar *") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = ciudad,
                onValueChange = { ciudad = it },
                label = { Text("Ciudad *") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = indicaciones,
                onValueChange = { indicaciones = it },
                label = { Text("Cómo llegar") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = tiempo,
                onValueChange = { tiempo = it },
                label = { Text("Tiempo recomendado") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio estimado") },
                modifier = Modifier.fillMaxWidth()
            )


            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onBackClick, modifier = Modifier.weight(1f)) {
                    Text("Cancelar")
                }

                Button(
                    onClick = {
                        if (nombre.isNotBlank() && ciudad.isNotBlank()) {
                            viewModel.agregarLugar(
                                viajeId = viajeId,
                                nombre = nombre,
                                ciudad = ciudad,
                                descripcion = descripcion,
                                indicaciones = indicaciones,
                                tiempoRecomendado = tiempo,
                                precio = precio
                            )
                        } else {
                            viewModel.setError(null)
                        }
                    },
                    modifier = Modifier.weight(1f),
                    enabled = !isLoading
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp))
                    } else {
                        Text("Agregar lugar")
                    }
                }
            }
        }
    }
}
