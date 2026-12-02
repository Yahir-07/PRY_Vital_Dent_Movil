package com.example.pry_vital_dent_movil.Modelo

data class DataMultimedia(
    val id: String = "",
    val tipo: String = "",
    val titulo: String = "",
    val descripcion: String = "",
    val duracion: String = "",
    val url: String = "",
    val urlMiniatura: String = ""
) {
    val esVideo: Boolean
        get() = tipo == TIPO_VIDEO

    companion object {
        const val TIPO_VIDEO = "video"
        const val TIPO_AUDIO = "audio"
    }
}
