package com.example.pry_vital_dent_movil.Modelo

data class DataTratamiento(
    val idTratamiento: String,
    val nombre: String,
    val detalle: String,
    val estado: String,
    val sesionActual: Int,
    val sesionTotal: Int
) {
    val progreso: Int
        get() = if (sesionTotal > 0) (sesionActual * 100) / sesionTotal else 0

    val textoSesion: String
        get() = "Sesión $sesionActual de $sesionTotal"

    val textoPorcentaje: String
        get() = "$progreso%"
}