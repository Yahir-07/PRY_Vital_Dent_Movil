package com.example.pry_vital_dent_movil.Presentador

import com.example.pry_vital_dent_movil.Modelo.DataMedicamento
import com.example.pry_vital_dent_movil.Modelo.DatosDetalleHistorial
import com.example.pry_vital_dent_movil.Modelo.DatosReceta
import com.example.pry_vital_dent_movil.Modelo.clsDetalleHistorialModelo
import com.example.pry_vital_dent_movil.Vista.clsDetalleHistorialVista

class clsDetalleHistorialPresentador(private val vista: clsDetalleHistorialVista) {

    private val modelo = clsDetalleHistorialModelo(vista)

    fun CargarDetalle(idHistorial: String) {
        // El logo se pide aparte; mientras llega se ve el logo que ya trae la app
        modelo.ObtenerLogo { urlLogo ->
            vista.MostrarLogo(urlLogo)
        }

        if (idHistorial.isBlank()) {
            vista.MostrarError("No se encontró el registro que tocaste.")
            return
        }

        modelo.ObtenerDetalle(idHistorial) { exito, mensaje, datos ->
            if (exito && datos != null) {
                MostrarDetalle(datos)
            } else {
                vista.MostrarError(mensaje.ifBlank { "No se pudo cargar el detalle." })
            }
        }
    }

    private fun MostrarDetalle(datos: DatosDetalleHistorial) {
        // orEmpty() cambia un null por "" y ifBlank { } pone un texto cuando viene vacío
        val doctor = datos.doctor.orEmpty()
        val especialidad = datos.especialidad.orEmpty()
        val diagnostico = datos.diagnostico.orEmpty().ifBlank { "Sin diagnóstico" }
        val observaciones = datos.observaciones.orEmpty().ifBlank { "Sin observaciones" }
        val seguimiento = datos.seguimiento.orEmpty()

        vista.MostrarFecha(datos.fecha.orEmpty())
        vista.MostrarConsulta(doctor, especialidad, diagnostico, observaciones)
        vista.MostrarFirma(doctor)

        // El seguimiento es opcional: si viene vacío se esconde esa fila
        if (seguimiento.isBlank()) {
            vista.OcultarSeguimiento()
        } else {
            vista.MostrarSeguimiento(seguimiento)
        }

        // Si la consulta no tuvo receta, en su lugar sale un aviso
        val receta = datos.receta
        if (receta == null) {
            vista.MostrarSinReceta()
        } else {
            MostrarReceta(receta)
        }
    }

    private fun MostrarReceta(receta: DatosReceta) {
        vista.LimpiarMedicamentos()

        // Cada medicamento se agrega numerado: "1. Ibuprofeno 400 mg", "2. Amoxicilina 500 mg"...
        var numero = 1
        for (medicamento in receta.medicamentos.orEmpty()) {
            val nombre = "$numero. ${medicamento.nombre.orEmpty()}"
            vista.AgregarMedicamento(nombre, ArmarIndicacion(medicamento))
            numero++
        }

        val indicaciones = receta.indicaciones.orEmpty().ifBlank { "Sin indicaciones" }
        vista.MostrarReceta(receta.folio.orEmpty(), indicaciones)
    }

    // Junta dosis, frecuencia y duración en una sola línea: "1 tableta · cada 8 horas · 3 días"
    // (si alguna viene vacía se salta, para que no queden puntos sueltos)
    private fun ArmarIndicacion(medicamento: DataMedicamento): String {
        val partes = listOf(medicamento.dosis, medicamento.frecuencia, medicamento.duracion)
        return partes.filter { !it.isNullOrBlank() }.joinToString(" · ")
    }
}

// Lógica: pide a la API la consulta que tocó el paciente y le dice a la vista qué mostrar paso a paso: fecha, datos del doctor, seguimiento y la receta con sus medicamentos (o un aviso si no hubo receta).
