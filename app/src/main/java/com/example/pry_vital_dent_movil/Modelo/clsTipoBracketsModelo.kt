package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsTipoBracketsModelo(private val contexto: Context) {

    fun ArmarMotivoValoracion(tratamiento: String): String {
        return "Valoración de $tratamiento"
    }

    // Trae los tratamientos publicados del Catálogo (la misma tabla que edita el admin en la web)
    fun ObtenerCatalogo(alTerminar: (exito: Boolean, mensaje: String, lista: List<DataCatalogo>) -> Unit) {
        val llamada = RetrofitClient.api.ObtenerCatalogo(RetrofitClient.URL_CORREOS + "catalogo.php")
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            alTerminar(exito, mensaje, datos.orEmpty())
        }
    }

    fun ObtenerEspecialidades(lista: List<DataCatalogo>): List<String> {
        return lista.mapNotNull { it.especialidad?.takeIf { nombre -> nombre.isNotBlank() } }.distinct()
    }

    // especialidad null = Todos
    fun Filtrar(lista: List<DataCatalogo>, especialidad: String?): List<DataCatalogo> {
        return if (especialidad == null) lista else lista.filter { it.especialidad == especialidad }
    }
}
