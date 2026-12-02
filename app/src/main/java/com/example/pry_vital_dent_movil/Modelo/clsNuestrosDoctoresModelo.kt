package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsNuestrosDoctoresModelo(private val contexto: Context) {

    fun ObtenerListaDoctores(alTerminar: (Boolean, String, List<DataDoctor>) -> Unit) {
        RetrofitClient.Ejecutar(contexto, RetrofitClient.api.ObtenerDoctores()) { exito, mensaje, datos ->
            alTerminar(exito, mensaje, datos ?: emptyList())
        }
    }
}
