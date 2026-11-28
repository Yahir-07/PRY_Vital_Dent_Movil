package com.example.pry_vital_dent_movil.Presentador

import com.example.pry_vital_dent_movil.Modelo.DataTratamiento
import com.example.pry_vital_dent_movil.Modelo.clsMisTratamientosModelo
import com.example.pry_vital_dent_movil.Vista.clsMisTratamientosVista

class clsMisTratamientosPresentador(private val vista: clsMisTratamientosVista) {

    private val modelo = clsMisTratamientosModelo(vista)

    // true = en la pestaña actual hay tratamientos en la lista
    private var hayTratamientos = false

    // true = abajo del botón se están viendo los tipos de brackets (en lugar de la lista)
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

            // Si la API respondió bien pero no tiene tratamientos, los brackets salen solos abajo del botón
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

    // El botón cambia entre la lista y los brackets.
    // Si no hay tratamientos, los brackets se quedan (no hay lista a la cual regresar).
    fun ClickAgregarTratamiento() {
        if (seVenBrackets && hayTratamientos) {
            MostrarLista()
        } else {
            MostrarBrackets()
        }
    }

    // Los brackets reemplazan a la lista; si hay tratamientos, el botón ofrece regresar a ellos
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

// Lógica: carga los tratamientos de la pestaña elegida; si no tiene ninguno en curso enseña los tipos de brackets abajo del botón, y si tiene, el botón cambia entre su lista y los brackets.
