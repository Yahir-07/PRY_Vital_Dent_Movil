package com.example.pry_vital_dent_movil.Modelo

data class DataHora(
    val hora: String,
    var isDisponible: Boolean,
    var isSeleccionada: Boolean = false,
    val valor: String = ""
)
