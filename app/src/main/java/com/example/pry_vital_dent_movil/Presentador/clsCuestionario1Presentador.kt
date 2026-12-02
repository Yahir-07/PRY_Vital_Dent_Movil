package com.example.pry_vital_dent_movil.Presentador

import com.example.pry_vital_dent_movil.Modelo.clsCodigoPostalModelo
import com.example.pry_vital_dent_movil.Modelo.clsCuestionario1Modelo
import com.example.pry_vital_dent_movil.Vista.clsCuestionario1Vista

class clsCuestionario1Presentador(private val vista: clsCuestionario1Vista) {

    private val modelo = clsCuestionario1Modelo(vista)
    private val codigoPostal = clsCodigoPostalModelo()

    private var cpEncontrado = ""

    fun CodigoPostalCambio(cp: String) {
        if (cpEncontrado != "" && cp != cpEncontrado) {
            cpEncontrado = ""
            vista.LimpiarDatosDomicilio()
        }

        if (cp.length != 5) return

        vista.MostrarBuscandoCodigoPostal(true)
        codigoPostal.BuscarCodigoPostal(cp) { datos, mensaje ->
            vista.MostrarBuscandoCodigoPostal(false)

            if (vista.CodigoPostalEscrito() != cp) return@BuscarCodigoPostal

            if (datos == null) {
                vista.MostrarErrorCodigoPostal(mensaje)
                return@BuscarCodigoPostal
            }

            cpEncontrado = cp
            vista.MostrarDatosCodigoPostal("${datos.municipio}, ${datos.estado}", datos.colonias)
        }
    }

    fun PrellenarNombre(nombreCompleto: String) {
        val palabras = nombreCompleto.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        if (palabras.isEmpty()) return

        val particulas = setOf("de", "del", "la", "las", "los", "y", "san", "santa")
        val bloques = mutableListOf<String>()
        var pendiente = ""
        for (palabra in palabras) {
            if (palabra.lowercase() in particulas) {
                pendiente = if (pendiente.isEmpty()) palabra else "$pendiente $palabra"
            } else {
                bloques.add(if (pendiente.isEmpty()) palabra else "$pendiente $palabra")
                pendiente = ""
            }
        }
        if (pendiente.isNotEmpty()) {
            if (bloques.isEmpty()) bloques.add(pendiente) else bloques[bloques.size - 1] += " $pendiente"
        }

        when (bloques.size) {
            1 -> vista.MostrarNombre(bloques[0], "", "")
            2 -> vista.MostrarNombre(bloques[0], bloques[1], "")
            else -> vista.MostrarNombre(
                bloques.dropLast(2).joinToString(" "),
                bloques[bloques.size - 2],
                bloques[bloques.size - 1]
            )
        }
    }

    fun ClickContinuar(
        nombre: String, apPaterno: String, apMaterno: String,
        fechaNac: String, sexo: String, telefono: String,
        cp: String, domicilio: String, localidad: String,
        calle: String, referencia: String
    ) {
        vista.LimpiarErrores()
        var valido = true

        if (nombre.isEmpty()) {
            vista.MostrarErrorCampo("nombre", "Este campo es obligatorio"); valido = false
        }
        if (apPaterno.isEmpty()) {
            vista.MostrarErrorCampo("apPaterno", "Este campo es obligatorio"); valido = false
        }
        if (fechaNac.isEmpty()) {
            vista.MostrarErrorCampo("fechaNac", "Este campo es obligatorio"); valido = false
        }
        if (sexo.isEmpty()) {
            vista.MostrarErrorCampo("sexo", "Selecciona una opción"); valido = false
        }
        if (telefono.isEmpty()) {
            vista.MostrarErrorCampo("telefono", "Este campo es obligatorio"); valido = false
        } else if (!Regex("^\\d{10}$").matches(telefono)) {
            vista.MostrarErrorCampo("telefono", "Ingresa un teléfono de 10 dígitos"); valido = false
        }

        if (!valido) {
            vista.MostrarMensaje("Por favor llena los campos obligatorios (*)")
            return
        }

        modelo.GuardarDatosPaso1(
            nombre, apPaterno, apMaterno, fechaNac, sexo,
            telefono, cp, domicilio, localidad, calle, referencia
        ) { exito, mensaje ->
            if (exito) {
                vista.IrAlPasoDos()
            } else {
                vista.MostrarMensaje(mensaje)
            }
        }
    }
}