package com.example.pry_vital_dent_movil.Presentador

import com.example.pry_vital_dent_movil.Modelo.DataTratamiento
import com.example.pry_vital_dent_movil.Modelo.clsMisTratamientosModelo
import com.example.pry_vital_dent_movil.Vista.clsMisTratamientosVista

class clsMisTratamientosPresentador(private val vista: clsMisTratamientosVista) {

    private val modelo = clsMisTratamientosModelo(vista)

    private var hayTratamientos = false

    private var seVenBrackets = false

    fun CargarTratamientosEnCurso() {
        modelo.ObtenerTratamientosEnCurso { exito, mensaje, lista ->
            vista.MostrarListaTratamientos(lista)
            vista.MostrarAviso(
                when {
                    !exito -> mensaje
                    lista.isEmpty() -> "No tienes tratamientos en curso. Conoce los tipos de brackets y solicita una valoración."
                    else -> "Toca un tratamiento para ver su avance sesión por sesión."
                }
            )

            hayTratamientos = lista.isNotEmpty()

            if (exito && lista.isEmpty()) {
                MostrarBrackets()
            } else {
                MostrarLista()
            }
        }
    }

    fun CargarTratamientosFinalizados() {
        modelo.ObtenerTratamientosFinalizados { exito, mensaje, lista ->
            vista.MostrarListaTratamientos(lista)
            vista.MostrarAviso(
                when {
                    !exito -> mensaje
                    lista.isEmpty() -> "Aún no tienes tratamientos finalizados."
                    else -> "Tratamientos completados con éxito."
                }
            )

            hayTratamientos = lista.isNotEmpty()
            MostrarLista()
        }
    }

    fun ClickTratamiento(tratamiento: DataTratamiento) {
        vista.IrADetalleTratamiento(tratamiento.idTratamiento)
    }

    fun ClickAgregarTratamiento() {
        if (seVenBrackets && hayTratamientos) {
            MostrarLista()
        } else {
            MostrarBrackets()
        }
    }

    private fun MostrarBrackets() {
        seVenBrackets = true
        vista.MostrarTiposBrackets()

        if (hayTratamientos) {
            vista.CambiarTextoBoton("Ver mis tratamientos")
        } else {
            vista.CambiarTextoBoton("Agregar tratamiento")
        }
    }

    private fun MostrarLista() {
        seVenBrackets = false
        vista.MostrarLista()
        vista.CambiarTextoBoton("Agregar tratamiento")
    }
}

