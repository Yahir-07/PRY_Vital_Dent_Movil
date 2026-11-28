package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsDetalleHistorialModelo(private val contexto: Context) {

    // GET detalle_historial.php?id=Q12 (o R5): la consulta con su doctor, su receta y sus medicamentos
    fun ObtenerDetalle(idHistorial: String, alTerminar: (Boolean, String, DatosDetalleHistorial?) -> Unit) {
        val llamada = RetrofitClient.api.ObtenerDetalleHistorial(clsSesion.ObtenerToken(contexto), idHistorial)

        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            alTerminar(exito && datos != null, mensaje, datos)
        }
    }

    // El logo del hosting (imagenes.php) para el membrete de la receta
    fun ObtenerLogo(alTerminar: (String?) -> Unit) {
        clsImagenesModelo.ObtenerImagenes(contexto) { imagenes ->
            alTerminar(imagenes[clsImagenesModelo.LOGO])
        }
    }
}

// Pide a detalle_historial.php la consulta que tocó el paciente y le pasa la respuesta al presentador; también trae la dirección del logo.
