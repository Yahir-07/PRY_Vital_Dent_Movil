package com.example.pry_vital_dent_movil.Presentador

import android.content.Context
import com.example.pry_vital_dent_movil.Modelo.DataHora
import com.example.pry_vital_dent_movil.Modelo.clsAgendarCitaModelo
import com.example.pry_vital_dent_movil.Vista.clsAgendarCitaVista

class clsAgendarCitaPresentador(private val vista: clsAgendarCitaVista) {

    private val modelo = clsAgendarCitaModelo(vista as Context)

    private var fechaSeleccionada: String = ""
    private var horaSeleccionada: String = ""
    private var idDoctor: String = ""

    fun AsignarDoctor(idDoctorElegido: String) {
        idDoctor = idDoctorElegido
    }

    fun CargarDoctores() {
        modelo.ObtenerDoctores { exito, mensaje, listaDoctores ->
            if (exito) {
                vista.MostrarDoctores(listaDoctores, idDoctor)
            } else {
                vista.MostrarMensaje(mensaje)
            }
        }
    }

    fun SeleccionarDoctor(idDoctorElegido: String) {
        idDoctor = idDoctorElegido
        if (fechaSeleccionada.isNotEmpty()) {
            SeleccionarFecha(fechaSeleccionada)
        }
    }

    fun SeleccionarFecha(fecha: String) {
        fechaSeleccionada = fecha
        horaSeleccionada = ""
        vista.MostrarFechaSeleccionada(fecha)

        modelo.ObtenerHorasDisponibles(fecha, idDoctor) { exito, mensaje, listaHoras ->
            vista.MostrarHorariosDisponibles(listaHoras)
            if (!exito || listaHoras.isEmpty()) {
                vista.MostrarMensaje(mensaje)
            } else if (listaHoras.none { it.isDisponible }) {
                vista.MostrarMensaje("Ya no hay horarios libres ese día, elige otra fecha")
            }
        }
    }

    fun SeleccionarHora(hora: DataHora) {
        if (hora.isDisponible) {
            horaSeleccionada = hora.valor.ifEmpty { hora.hora }
            vista.MostrarMensaje("Hora seleccionada: ${hora.hora}")
        } else {
            vista.MostrarMensaje("Este horario no está disponible")
        }
    }

    fun ClickConfirmarCita(motivo: String) {
        if (fechaSeleccionada.isEmpty()) {
            vista.MostrarMensaje("Selecciona una fecha en el calendario")
            return
        }
        if (horaSeleccionada.isEmpty()) {
            vista.MostrarMensaje("Selecciona un horario disponible")
            return
        }
        if (motivo.isEmpty()) {
            vista.MostrarMensaje("Elige o escribe el motivo de la cita")
            return
        }

        modelo.RegistrarCita(fechaSeleccionada, horaSeleccionada, motivo, idDoctor) { exito, mensaje ->
            vista.MostrarMensaje(mensaje)
            if (exito) {
                vista.IrACofirmacionCita()
            } else {
                SeleccionarFecha(fechaSeleccionada)
            }
        }
    }
}
