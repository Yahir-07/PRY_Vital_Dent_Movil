package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsRealizarPagoModelo(private val contexto: Context) {

    private val preferencias = contexto.getSharedPreferences("VitalDentPagos", Context.MODE_PRIVATE)

    fun ObtenerOpcionesPago(alTerminar: (Boolean, String, List<DataOpcionPago>, Boolean) -> Unit) {
        val llamada = RetrofitClient.api.ObtenerOpcionesPago(clsSesion.ObtenerToken(contexto))
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            alTerminar(exito, mensaje, datos?.opciones ?: emptyList(), datos?.mercadoPagoActivo ?: false)
        }
    }

    fun CrearPago(idTratamiento: String, monto: Double, claveIntento: String, alTerminar: (Boolean, String, DatosPagoCreado?) -> Unit) {
        val llamada = RetrofitClient.api.CrearPago(
            clsSesion.ObtenerToken(contexto),
            SolicitudPago(idTratamiento, monto, claveIntento)
        )
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            alTerminar(exito && datos != null, mensaje, datos)
        }
    }

    fun ConsultarEstadoPago(referencia: String, alTerminar: (Boolean, String, DatosEstadoPago?) -> Unit) {
        val llamada = RetrofitClient.api.ConsultarEstadoPago(clsSesion.ObtenerToken(contexto), referencia)
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            alTerminar(exito && datos != null, mensaje, datos)
        }
    }

    fun GuardarPagoEnCurso(referencia: String) {
        preferencias.edit().putString("PAGO_EN_CURSO", referencia).apply()
    }

    fun ObtenerPagoEnCurso(): String = preferencias.getString("PAGO_EN_CURSO", "") ?: ""

    fun BorrarPagoEnCurso() {
        preferencias.edit().remove("PAGO_EN_CURSO").apply()
    }

    fun HuellaPagosActiva(): Boolean = clsSesion.HuellaPagosActiva(contexto)
}
