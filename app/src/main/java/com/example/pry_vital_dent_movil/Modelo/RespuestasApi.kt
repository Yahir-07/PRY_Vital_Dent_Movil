package com.example.pry_vital_dent_movil.Modelo

data class RespuestaApi<T>(
    val exito: Boolean,
    val mensaje: String?,
    val datos: T?
)


data class SolicitudLogin(val correo: String, val contrasena: String)

data class SolicitudRegistro(val nombre: String, val correo: String, val contrasena: String, val telefono: String = "")

data class SolicitudCuestionario(
    val correo: String, val contrasena: String,
    val nombre: String, val telefono: String, val fechaNacimiento: String,
    val sexo: String, val domicilio: String,
    val tipoSangre: String, val sangrado: String, val enfermedades: String,
    val medicamentos: String, val motivoConsulta: String, val observaciones: String,
    val contactoEmergencia: String, val parentesco: String,
    val telEmergencia: String, val telEmergenciaAlterno: String
)
data class SolicitudCambioContrasena(val actual: String, val nueva: String)

data class SolicitudFotoPerfil(val foto: String)

data class SolicitudCita(val fecha: String, val hora: String, val motivo: String, val idDoctor: String = "")


data class DatosLogin(
    val token: String,
    val nombre: String,
    val idPaciente: Long,
    val cuestionarioCompleto: Boolean
)

data class DatosRegistro(val idUsuario: Long)

data class DatosInicio(
    val nombre: String,
    val citaTitulo: String,
    val citaDetalle: String,
    val tratamientoNombre: String,
    val pagosTexto: String
)

data class DatosPerfil(
    val nombre: String,
    val telefono: String,
    val correo: String,
    val domicilio: String
)


data class SolicitudActualizarPerfil(val telefono: String, val correo: String, val domicilio: String)

data class RespuestaCopomex(val error: Boolean, val response: DatosCopomex?)

data class DatosCopomex(val asentamiento: Any?, val municipio: String?, val estado: String?)

data class DatosCodigoPostal(val municipio: String, val estado: String, val colonias: List<String>)

data class DatosPagos(
    val saldoMonto: String,
    val saldoConcepto: String,
    val lista: List<DataPago>?
)

data class DatosHistorial(
    val alergias: List<String>?,
    val historial: List<DataHistorial>?
)

data class DatosPerfilDoctor(
    val idDoctor: String,
    val iniciales: String,
    val nombre: String,
    val especialidad: String,
    val clinica: String,
    val cedula: String,
    val descripcion: String,
    val otros: List<DataDoctorCompacto>?
)

data class DatosAvanceTratamiento(
    val idTratamiento: String,
    val nombre: String,
    val porcentaje: String,
    val sesiones: String,
    val finEstimado: String,
    val estado: String,
    val avances: List<DataAvance>?
)

data class DatosFotoPerfil(val foto: String?)


data class DatosDetalleHistorial(
    val fecha: String?,
    val doctor: String?,
    val especialidad: String?,
    val diagnostico: String?,
    val observaciones: String?,
    val seguimiento: String?,
    val receta: DatosReceta?
)

data class DatosReceta(
    val folio: String?,
    val indicaciones: String?,
    val medicamentos: List<DataMedicamento>?
)
