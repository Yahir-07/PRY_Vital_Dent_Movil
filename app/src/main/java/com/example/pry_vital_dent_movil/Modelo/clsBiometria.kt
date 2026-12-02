package com.example.pry_vital_dent_movil.Modelo

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_WEAK
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

class clsBiometria(private val actividad: FragmentActivity) {

    companion object {
        private const val AUTENTICADORES = BIOMETRIC_WEAK

        const val MAX_INTENTOS = 3
    }

    private var alExito: () -> Unit = {}
    private var alError: (String) -> Unit = {}
    private var alCancelar: () -> Unit = {}
    private var alIntentoFallido: (Int) -> Unit = {}
    private var mensajeSinIntentos = ""
    private var intentosFallidos = 0

    private lateinit var lector: BiometricPrompt

    init {
        lector = BiometricPrompt(
            actividad,
            ContextCompat.getMainExecutor(actividad),
            object : BiometricPrompt.AuthenticationCallback() {

                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    alExito()
                }

                override fun onAuthenticationFailed() {
                    intentosFallidos++
                    if (intentosFallidos >= MAX_INTENTOS) {
                        lector.cancelAuthentication()
                        alError(mensajeSinIntentos)
                    } else {
                        alIntentoFallido(MAX_INTENTOS - intentosFallidos)
                    }
                }

                override fun onAuthenticationError(codigo: Int, mensaje: CharSequence) {
                    when (codigo) {
                        BiometricPrompt.ERROR_NEGATIVE_BUTTON,
                        BiometricPrompt.ERROR_USER_CANCELED -> alCancelar()

                        BiometricPrompt.ERROR_CANCELED ->
                            if (intentosFallidos < MAX_INTENTOS) alCancelar()

                        BiometricPrompt.ERROR_LOCKOUT,
                        BiometricPrompt.ERROR_LOCKOUT_PERMANENT ->
                            alError("El lector se bloqueó por muchos intentos. Desbloquea tu celular con tu PIN e inténtalo de nuevo.")

                        else -> alError(mensaje.toString())
                    }
                }
            }
        )
    }

    fun EstaDisponible(): Boolean =
        BiometricManager.from(actividad).canAuthenticate(AUTENTICADORES) == BiometricManager.BIOMETRIC_SUCCESS

    fun MotivoNoDisponible(): String =
        when (BiometricManager.from(actividad).canAuthenticate(AUTENTICADORES)) {
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE ->
                "Este celular no tiene lector de huella ni reconocimiento facial."
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED ->
                "No tienes una huella o rostro registrado. Agrégalo en Ajustes > Seguridad de tu celular."
            else ->
                "El lector de huella no está disponible en este momento. Intenta más tarde."
        }


    fun Autenticar(
        titulo: String,
        subtitulo: String,
        alExito: () -> Unit,
        alError: (String) -> Unit,
        alCancelar: () -> Unit = {},
        alIntentoFallido: (Int) -> Unit = {},
        mensajeSinIntentos: String = "Demasiados intentos. Ingresa con tu correo y contraseña."
    ) {
        if (!EstaDisponible()) {
            alError(MotivoNoDisponible())
            return
        }

        this.alExito = alExito
        this.alError = alError
        this.alCancelar = alCancelar
        this.alIntentoFallido = alIntentoFallido
        this.mensajeSinIntentos = mensajeSinIntentos
        intentosFallidos = 0

        val info = BiometricPrompt.PromptInfo.Builder()
            .setTitle(titulo)
            .setSubtitle(subtitulo)
            .setNegativeButtonText("Cancelar")
            .setAllowedAuthenticators(AUTENTICADORES)
            .setConfirmationRequired(false)
            .build()

        lector.authenticate(info)
    }
}
