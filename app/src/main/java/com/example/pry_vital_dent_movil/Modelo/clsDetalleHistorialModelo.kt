package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsDetalleHistorialModelo(private val contexto: Context) {

    fun ObtenerDetalle(idHistorial: String, alTerminar: (Boolean, String, DatosDetalleHistorial?) -> Unit) {
        val llamada = RetrofitClient.api.ObtenerDetalleHistorial(clsSesion.ObtenerToken(contexto), idHistorial)

        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            alTerminar(exito && datos != null, mensaje, datos)
        }
    }

    fun ObtenerLogo(alTerminar: (String?) -> Unit) {
        clsImagenesModelo.ObtenerImagenes(contexto) { imagenes ->
            alTerminar(imagenes[clsImagenesModelo.LOGO])
        }
    }
}

