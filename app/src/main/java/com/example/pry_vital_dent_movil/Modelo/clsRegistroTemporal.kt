package com.example.pry_vital_dent_movil.Modelo

object clsRegistroTemporal {

    var correo = ""
    var contrasena = ""

    var nombre = ""
    var telefono = ""
    var fechaNacimiento = ""
    var sexo = ""
    var domicilio = ""

    var tipoSangre = ""
    var sangrado = "no"
    var enfermedades = ""
    var medicamentos = ""
    var motivoConsulta = ""
    var observaciones = ""

    fun Iniciar(correo: String, contrasena: String) {
        Limpiar()
        this.correo = correo
        this.contrasena = contrasena
    }

    fun HayCuenta(): Boolean = correo.isNotEmpty() && contrasena.isNotEmpty()

    fun Limpiar() {
        correo = ""; contrasena = ""
        nombre = ""; telefono = ""; fechaNacimiento = ""; sexo = ""; domicilio = ""
        tipoSangre = ""; sangrado = "no"; enfermedades = ""; medicamentos = ""
        motivoConsulta = ""; observaciones = ""
    }
}