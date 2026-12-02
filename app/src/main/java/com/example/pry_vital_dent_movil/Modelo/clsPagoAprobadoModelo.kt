package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsPagoAprobadoModelo(private val contexto: Context) {

    fun ObtenerDetallesComprobante(referencia: String, alTerminar: (Boolean, String, DataComprobante?) -> Unit) {
        val llamada = RetrofitClient.api.ConsultarEstadoPago(clsSesion.ObtenerToken(contexto), referencia)
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            val comprobante = if (exito && datos?.estado == "aprobado") datos.comprobante else null
            alTerminar(comprobante != null, mensaje, comprobante)
        }
    }
}
