package com.example.pry_vital_dent_movil.Modelo


data class SolicitudPago(val idTratamiento: String, val monto: Double, val claveIntento: String)

data class DataOpcionPago(
    val idTratamiento: String,
    val concepto: String,
    val saldo: Double,
    val saldoTexto: String
)

data class DatosOpcionesPago(
    val opciones: List<DataOpcionPago>?,
    val mercadoPagoActivo: Boolean
)

data class DatosPagoCreado(
    val referencia: String,
    val urlPago: String,
    val concepto: String,
    val monto: String
)

data class DataComprobante(
    val folio: String,
    val concepto: String,
    val monto: String,
    val fecha: String,
    val medio: String,
    val autorizado: String
)

data class DatosEstadoPago(
    val estado: String,
    val comprobante: DataComprobante?
)
