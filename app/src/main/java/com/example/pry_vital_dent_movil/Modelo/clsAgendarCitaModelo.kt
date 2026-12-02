package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsAgendarCitaModelo(private val contexto: Context) {

    fun ObtenerHorasDisponibles(fecha: String, idDoctor: String, alTerminar: (Boolean, String, List<DataHora>) -> Unit) {
        val llamada = RetrofitClient.api.ObtenerHorarios(clsSesion.ObtenerToken(contexto), fecha, idDoctor)

        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, datos ->
            alTerminar(exito, mensaje, datos ?: emptyList())
        }
    }

    fun RegistrarCita(fecha: String, hora: String, motivo: String, idDoctor: String, alTerminar: (Boolean, String) -> Unit) {
        val llamada = RetrofitClient.api.AgendarCita(
            clsSesion.ObtenerToken(contexto),
            SolicitudCita(fecha, hora, motivo, idDoctor)
        )

        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, cita ->
            if (exito && cita != null) {
                clsCorreosModelo.EnviarCorreoCita(cita.idCita, clsCorreosModelo.TIPO_REGISTRADA)
            }
            alTerminar(exito, mensaje)
        }
    }
}
