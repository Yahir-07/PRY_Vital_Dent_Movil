package com.example.pry_vital_dent_movil.Presentador

import com.example.pry_vital_dent_movil.Modelo.clsValidacionBiometricaModelo
import com.example.pry_vital_dent_movil.Vista.clsValidacionBiometricaVista

class clsValidacionBiometricaPresentador(private val vista: clsValidacionBiometricaVista) {

    private val modelo = clsValidacionBiometricaModelo(vista)

    fun AlIniciar() {
        vista.SolicitarHuella(modelo.MensajeSinIntentos())
    }

    fun ClickEscanearHuella() {
        vista.SolicitarHuella(modelo.MensajeSinIntentos())
    }

    fun HuellaReconocida() {
        vista.MostrarMensaje(modelo.MensajeHuellaReconocida())
        vista.IrAPagoAprobado()
    }

    fun IntentoFallido(intentosRestantes: Int) {
        vista.MostrarError(modelo.MensajeIntentoFallido(intentosRestantes))
    }

    fun HuellaNoValidada(mensaje: String) {
        vista.MostrarError(mensaje)
        vista.CancelarYRegresar()
    }

    fun LectorCancelado() {
        vista.MostrarAviso(modelo.MensajeLectorCancelado())
    }

    fun ClickCancelarPago() {
        vista.CancelarYRegresar()
    }
}
