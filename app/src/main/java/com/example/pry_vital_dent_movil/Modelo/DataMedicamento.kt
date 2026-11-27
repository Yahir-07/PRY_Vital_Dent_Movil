package com.example.pry_vital_dent_movil.Modelo

data class DataMedicamento(
    val nombre: String?,      // Ej: "Ibuprofeno 400 mg"
    val dosis: String?,       // Ej: "1 tableta"
    val frecuencia: String?,  // Ej: "cada 8 horas"
    val duracion: String?     // Ej: "3 días"
)
