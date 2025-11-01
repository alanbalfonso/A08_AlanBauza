package com.example.alanlistados

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.alanlistados.ui.screens.VideojuegoFormScreen
import com.example.alanlistados.ui.screens.VideojuegoListScreen
import com.example.alanlistados.ui.theme.AlanListadosTheme
import com.example.alanlistados.viewmodel.VideojuegoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlanListadosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    VideojuegoApp()
                }
            }
        }
    }
}

@Composable
fun VideojuegoApp() {
    val viewModel: VideojuegoViewModel = viewModel()
    var currentScreen by remember { mutableStateOf<Screen>(Screen.List) }
    var editingVideojuegoId by remember { mutableStateOf<String?>(null) }

    when (currentScreen) {
        Screen.List -> {
            VideojuegoListScreen(
                viewModel = viewModel,
                onAgregarClick = {
                    editingVideojuegoId = null
                    currentScreen = Screen.Form
                },
                onEditarClick = { id ->
                    editingVideojuegoId = id
                    currentScreen = Screen.Form
                }
            )
        }
        Screen.Form -> {
            VideojuegoFormScreen(
                viewModel = viewModel,
                videojuegoId = editingVideojuegoId,
                onNavigateBack = {
                    currentScreen = Screen.List
                    editingVideojuegoId = null
                }
            )
        }
    }
}

sealed class Screen {
    object List : Screen()
    object Form : Screen()
}
