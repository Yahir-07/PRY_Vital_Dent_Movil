package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsBienvenidoModelo(private val contexto: Context) {

    fun ObtenerTokenGuardado(): String {
        return clsSesion.ObtenerToken(contexto)
    }
    
    fun ObtenerImagenes(alTerminar: (Map<String, String>) -> Unit) {
        clsImagenesModelo.ObtenerImagenes(contexto, alTerminar)
    }
}
