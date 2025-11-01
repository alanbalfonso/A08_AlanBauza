package com.example.alanlistados.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.alanlistados.model.Videojuego
import com.example.alanlistados.viewmodel.VideojuegoViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideojuegoListScreen(
    viewModel: VideojuegoViewModel,
    onAgregarClick: () -> Unit,
    onEditarClick: (String) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    var videojuegoToDelete by remember { mutableStateOf<Videojuego?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Videojuegos") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Button(
                onClick = onAgregarClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("+ Agregar Videojuego")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (viewModel.videojuegos.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay videojuegos registrados")
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(viewModel.videojuegos) { videojuego ->
                        VideojuegoItem(
                            videojuego = videojuego,
                            onEditClick = { onEditarClick(videojuego.id) },
                            onDeleteClick = {
                                videojuegoToDelete = videojuego
                                showDeleteDialog = true
                            }
                        )
                    }
                }
            }
        }

        if (showDeleteDialog && videojuegoToDelete != null) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                title = { Text("Confirmar eliminación") },
                text = { Text("¿Desea eliminar '${videojuegoToDelete?.titulo}'?") },
                confirmButton = {
                    Button(
                        onClick = {
                            videojuegoToDelete?.let { viewModel.eliminarVideojuego(it.id) }
                            showDeleteDialog = false
                            videojuegoToDelete = null
                        }
                    ) {
                        Text("Eliminar")
                    }
                },
                dismissButton = {
                    Button(onClick = { showDeleteDialog = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun VideojuegoItem(
    videojuego: Videojuego,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = "Título: ${videojuego.titulo}",
            fontSize = 16.sp
        )
        Text(
            text = "Fecha de estreno: ${dateFormat.format(videojuego.fechaEstreno)}",
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onEditClick,
                modifier = Modifier.weight(1f)
            ) {
                Text("Editar")
            }
            Button(
                onClick = onDeleteClick,
                modifier = Modifier.weight(1f)
            ) {
                Text("Eliminar")
            }
        }
        Divider(modifier = Modifier.padding(top = 8.dp))
    }
}
