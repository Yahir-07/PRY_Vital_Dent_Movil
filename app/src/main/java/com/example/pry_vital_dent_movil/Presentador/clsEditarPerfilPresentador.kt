package com.example.pry_vital_dent_movil.Presentador

import android.util.Patterns
import com.example.pry_vital_dent_movil.Modelo.clsCodigoPostalModelo
import com.example.pry_vital_dent_movil.Modelo.clsEditarPerfilModelo
import com.example.pry_vital_dent_movil.Vista.clsEditarPerfilVista

class clsEditarPerfilPresentador(private val vista: clsEditarPerfilVista) {

    private val modelo = clsEditarPerfilModelo(vista)
    private val codigoPostal = clsCodigoPostalModelo()
    private var domicilioActual = ""
    private var cpEncontrado = ""
    private var municipio = ""
    private var estado = ""

    private var guardando = false

    fun MostrarDatosActuales(telefono: String, correo: String, domicilio: String) {
        domicilioActual = domicilio
        vista.MostrarDatosActuales(telefono, correo, domicilio)
    }

    fun CodigoPostalCambio(cp: String) {
        if (cp != cpEncontrado) {
            cpEncontrado = ""
            municipio = ""
            estado = ""
            vista.LimpiarDatosDomicilio()
        }

        if (cp.length == 5) {
            vista.MostrarBuscandoCodigoPostal(true)
            codigoPostal.BuscarCodigoPostal(cp) { datos, mensaje ->
                vista.MostrarBuscandoCodigoPostal(false)

                if (vista.CodigoPostalEscrito() != cp) return@BuscarCodigoPostal

                if (datos == null) {
                    vista.MostrarErrorCodigoPostal(mensaje)
                    return@BuscarCodigoPostal
                }

                cpEncontrado = cp
                municipio = datos.municipio
                estado = datos.estado
                vista.MostrarDatosCodigoPostal(datos.municipio, datos.estado, datos.colonias)
            }
        }
    }

    fun ClickGuardarCambios(telefono: String, correo: String, cp: String, colonia: String, calle: String) {
        if (guardando) return
        vista.LimpiarErrores()

        if (telefono.length != 10 || !telefono.all { it.isDigit() }) {
            vista.MostrarErrorTelefono("El teléfono debe tener 10 números")
            return
        }
        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            vista.MostrarErrorCorreo("Escribe un correo válido")
            return
        }

        val domicilio: String
        val noCambioDomicilio = cp.isEmpty() && colonia.isEmpty() && calle.isEmpty()

        if (noCambioDomicilio) {
            domicilio = if (domicilioActual == "Sin domicilio registrado") "" else domicilioActual
        } else {
            if (cp.length != 5 || cp != cpEncontrado) {
                vista.MostrarErrorCodigoPostal("Escribe un código postal válido de 5 números")
                return
            }
            if (colonia.isEmpty()) {
                vista.MostrarErrorColonia("Elige tu colonia")
                return
            }
            if (calle.isEmpty()) {
                vista.MostrarErrorCalle("Escribe tu calle y número")
                return
            }
            domicilio = ArmarDomicilio(calle, colonia, cp)
        }

        guardando = true
        vista.MostrarGuardando(true)
        modelo.GuardarContacto(telefono, correo.lowercase(), domicilio) { exito, mensaje ->
            guardando = false
            vista.MostrarGuardando(false)

            if (exito) {
                vista.MostrarDatosGuardados("Tus datos se guardaron")
            } else {
                vista.MostrarMensaje(mensaje)
            }
        }
    }

    private fun ArmarDomicilio(calle: String, colonia: String, cp: String): String {
        val partes = listOf(calle, "Col. $colonia", municipio, estado, "C.P. $cp")
        return partes.filter { it.isNotBlank() }.joinToString(", ").take(200)
    }

    fun ClickAceptarGuardado() {
        vista.RegresarAlPerfil()
    }

    fun ClickCancelar() {
        vista.RegresarAlPerfil()
    }
}

