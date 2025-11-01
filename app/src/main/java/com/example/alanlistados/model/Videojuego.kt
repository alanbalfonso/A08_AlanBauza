package com.example.alanlistados.model

import java.util.Date
import java.util.UUID

data class Videojuego(
    val id: String = UUID.randomUUID().toString(),
    val titulo: String,
    val fechaEstreno: Date
)
