package com.example.alanlistados.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.example.alanlistados.model.Videojuego
import java.util.Date

class VideojuegoViewModel : ViewModel() {
    private val _videojuegos = mutableStateListOf<Videojuego>()
    val videojuegos: SnapshotStateList<Videojuego> = _videojuegos

    init {
        // Datos de ejemplo
        _videojuegos.addAll(
            listOf(
                Videojuego(
                    titulo = "The Legend of Zelda: Breath of the Wild",
                    fechaEstreno = Date(1488326400000) // 1 de marzo 2017
                ),
                Videojuego(
                    titulo = "Super Mario Odyssey",
                    fechaEstreno = Date(1509062400000) // 27 de octubre 2017
                ),
                Videojuego(
                    titulo = "Elden Ring",
                    fechaEstreno = Date(1645660800000) // 25 de febrero 2022
                )
            )
        )
    }

    fun agregarVideojuego(videojuego: Videojuego) {
        _videojuegos.add(videojuego)
    }

    fun actualizarVideojuego(videojuego: Videojuego) {
        val index = _videojuegos.indexOfFirst { it.id == videojuego.id }
        if (index != -1) {
            _videojuegos[index] = videojuego
        }
    }

    fun eliminarVideojuego(id: String) {
        _videojuegos.removeAll { it.id == id }
    }

    fun obtenerVideojuegoPorId(id: String): Videojuego? {
        return _videojuegos.find { it.id == id }
    }
}
