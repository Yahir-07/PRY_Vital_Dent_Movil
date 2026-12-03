package com.example.pry_vital_dent_movil.Modelo

// Un tratamiento del Catálogo que el admin publica desde la web (APIs-VD/catalogo.php)
data class DataCatalogo(
    val id: Int,
    val especialidad: String?,
    val categoria: String?,
    val nombre: String,
    val descripcion: String?,
    val caracteristicas: List<String>?,
    val precio: String?,
    val imagen: String?
)
