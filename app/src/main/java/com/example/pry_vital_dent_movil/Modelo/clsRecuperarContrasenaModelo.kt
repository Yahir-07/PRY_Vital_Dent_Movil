package com.example.pry_vital_dent_movil.Modelo

import android.content.Context

class clsRecuperarContrasenaModelo(private val contexto: Context) {

    private val url = RetrofitClient.URL_CORREOS + "recuperar_contrasena.php"

    fun EnviarCodigo(correo: String, alTerminar: (Boolean, String) -> Unit) {
        val llamada = RetrofitClient.api.RecuperarContrasena(url, "enviar", correo, "", "")
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, _ ->
            alTerminar(exito, mensaje)
        }
    }

    fun CambiarContrasena(correo: String, codigo: String, nueva: String, alTerminar: (Boolean, String) -> Unit) {
        val llamada = RetrofitClient.api.RecuperarContrasena(url, "cambiar", correo, codigo, nueva)
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, _ ->
            alTerminar(exito, mensaje)
        }
    }
}
