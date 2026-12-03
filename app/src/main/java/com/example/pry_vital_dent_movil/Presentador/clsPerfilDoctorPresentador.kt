package com.example.pry_vital_dent_movil.Presentador

import com.example.pry_vital_dent_movil.Modelo.DataDoctorCompacto
import com.example.pry_vital_dent_movil.Modelo.clsPerfilDoctorModelo
import com.example.pry_vital_dent_movil.Vista.clsPerfilDoctorVista

class clsPerfilDoctorPresentador(private val vista: clsPerfilDoctorVista) {

    private val modelo = clsPerfilDoctorModelo(vista)
    private var idDoctorActual: String = ""
    private var telefonoConsultorio: String = "7718589855"

    // idDoctor vacío = primer doctor de la lista
    fun CargarDatosDoctor(idDoctor: String) {
        modelo.ObtenerPerfilDoctor(idDoctor) { exito, mensaje, datos ->
            if (exito && datos != null) {
                idDoctorActual = datos.idDoctor
                vista.MostrarDetalles(datos.iniciales, datos.nombre, datos.especialidad, datos.clinica, datos.cedula, datos.descripcion)
                vista.MostrarFoto(datos.fotoUrl)
                vista.MostrarOtrosDoctores(datos.otros ?: emptyList())
                // Teléfono del consultorio que edita el admin; solo dígitos y + para marcar
                datos.telefono?.filter { it.isDigit() || it == '+' }?.takeIf { it.isNotEmpty() }?.let { telefonoConsultorio = it }
            } else {
                vista.MostrarMensaje(mensaje)
            }
        }
    }

    fun SeleccionarOtroDoctor(doctor: DataDoctorCompacto) {
        vista.MostrarMensaje("Abriendo perfil de: ${doctor.nombre}")
        CargarDatosDoctor(doctor.idDoctor)
    }

    fun ClickAgendarCita() {
        vista.IrAAgendarCita(idDoctorActual)
    }

    fun ClickLlamarConsultorio() {
        vista.LlamarConsultorio(telefonoConsultorio)
    }
}
