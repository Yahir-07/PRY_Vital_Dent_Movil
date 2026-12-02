package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsSesionPorTerminarModelo(private val contexto: Context) {

    fun RenovarSesion(alTerminar: (String) -> Unit) {
        alTerminar("Sesión extendida correctamente")
    }

    fun DestruirSesion(alTerminar: () -> Unit) {
        alTerminar()
    }
}