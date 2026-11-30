package com.example.pry_vital_dent_movil.Modelo

object clsValidarContrasena {

    fun Validar(contrasena: String): String? {
        if (contrasena.length < 8)
            return "La contraseña debe tener al menos 8 caracteres"
        if (!contrasena.any { it.isUpperCase() })
            return "La contraseña debe tener al menos una mayúscula"
        if (!contrasena.any { it.isLowerCase() })
            return "La contraseña debe tener al menos una minúscula"
        if (!contrasena.any { it.isDigit() })
            return "La contraseña debe tener al menos un número"
        if (!contrasena.any { !it.isLetterOrDigit() })
            return "La contraseña debe tener al menos un carácter especial (ej. @, #, $, !)"
        return null
    }
}