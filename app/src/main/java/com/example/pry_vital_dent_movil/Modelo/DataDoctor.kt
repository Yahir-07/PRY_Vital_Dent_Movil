package com.example.pry_vital_dent_movil.Modelo

data class DataDoctor(
    val iniciales: String,
    val nombre: String,
    val especialidad: String,
    val descripcion: String,
    val cedula: String,
    val idDoctor: String = "",
    val fotoUrl: String? = null   // foto que sube el admin en la web; null = se muestran las iniciales
)
