package com.example.alanlistados.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.alanlistados.model.Videojuego
import com.example.alanlistados.viewmodel.VideojuegoViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideojuegoFormScreen(
    viewModel: VideojuegoViewModel,
    videojuegoId: String?,
    onNavigateBack: () -> Unit
) {
    val videojuego = videojuegoId?.let { viewModel.obtenerVideojuegoPorId(it) }
    val isEditing = videojuego != null

    var titulo by remember { mutableStateOf(videojuego?.titulo ?: "") }
    var fechaEstreno by remember { mutableStateOf(videojuego?.fechaEstreno ?: Date()) }
    var showDatePicker by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Editar Videojuego" else "Nuevo Videojuego") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Título:")
            TextField(
                value = titulo,
                onValueChange = {
                    titulo = it
                    errorMessage = ""
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Ingrese el título del videojuego") }
            )

            Text("Fecha de estreno:")
            TextField(
                value = dateFormat.format(fechaEstreno),
                onValueChange = { },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                enabled = false
            )

            Button(
                onClick = { showDatePicker = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Seleccionar Fecha")
            }

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onNavigateBack,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancelar")
                }
                Button(
                    onClick = {
                        if (titulo.isBlank()) {
                            errorMessage = "El título es obligatorio"
                        } else {
                            val nuevoVideojuego = Videojuego(
                                id = videojuego?.id ?: UUID.randomUUID().toString(),
                                titulo = titulo,
                                fechaEstreno = fechaEstreno
                            )

                            if (isEditing) {
                                viewModel.actualizarVideojuego(nuevoVideojuego)
                            } else {
                                viewModel.agregarVideojuego(nuevoVideojuego)
                            }
                            onNavigateBack()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Guardar")
                }
            }
        }

        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                onDateSelected = { selectedDate ->
                    fechaEstreno = selectedDate
                    showDatePicker = false
                },
                initialDate = fechaEstreno
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialog(
    onDismissRequest: () -> Unit,
    onDateSelected: (Date) -> Unit,
    initialDate: Date
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialDate.time
    )

    DatePickerDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            Button(
                onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        onDateSelected(Date(millis))
                    }
                }
            ) {
                Text("Aceptar")
            }
        },
        dismissButton = {
            Button(onClick = onDismissRequest) {
                Text("Cancelar")
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}
