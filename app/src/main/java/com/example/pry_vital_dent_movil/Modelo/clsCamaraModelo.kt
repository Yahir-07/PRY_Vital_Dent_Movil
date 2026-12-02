package com.example.pry_vital_dent_movil.Modelo

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Paint
import android.media.ExifInterface
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.Base64
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.pry_vital_dent_movil.R
import java.io.ByteArrayOutputStream
import java.io.File

class clsCamaraModelo(private val contexto: Context) {

    private val url = RetrofitClient.URL_CORREOS + "foto_perfil.php"
    private val hiloPrincipal = Handler(Looper.getMainLooper())

    companion object {
        const val TAMANO_FOTO = 512
        const val CALIDAD_JPG = 85
    }

    fun CrearArchivoParaFoto(): Uri {
        val carpeta = File(contexto.cacheDir, "fotos").apply { mkdirs() }
        val archivo = File(carpeta, "foto_perfil.jpg")
        if (archivo.exists()) archivo.delete()
        return FileProvider.getUriForFile(contexto, contexto.packageName + ".fileprovider", archivo)
    }

    fun PrepararFoto(uri: Uri, alTerminar: (Bitmap?) -> Unit) {
        Thread {
            val foto = try { LeerYAjustar(uri) } catch (e: Exception) { null }
            hiloPrincipal.post { alTerminar(foto) }
        }.start()
    }

    fun ObtenerFoto(alTerminar: (Bitmap?) -> Unit) {
        val token = clsSesion.ObtenerToken(contexto)
        if (token.isEmpty()) {
            alTerminar(null)
            return
        }
        val llamada = RetrofitClient.api.ObtenerFotoPerfil(url, token)
        RetrofitClient.Ejecutar(contexto, llamada) { exito, _, datos ->
            val base64 = datos?.foto
            if (!exito || base64.isNullOrEmpty()) {
                alTerminar(null)
                return@Ejecutar
            }
            val bytes = try { Base64.decode(base64, Base64.DEFAULT) } catch (e: IllegalArgumentException) { null }
            alTerminar(bytes?.let { BitmapFactory.decodeByteArray(it, 0, it.size) })
        }
    }

    fun GuardarFoto(foto: Bitmap, alTerminar: (Boolean, String) -> Unit) {
        val salida = ByteArrayOutputStream()
        foto.compress(Bitmap.CompressFormat.JPEG, CALIDAD_JPG, salida)
        val base64 = Base64.encodeToString(salida.toByteArray(), Base64.NO_WRAP)

        val llamada = RetrofitClient.api.GuardarFotoPerfil(url, clsSesion.ObtenerToken(contexto), SolicitudFotoPerfil(base64))
        RetrofitClient.Ejecutar(contexto, llamada) { exito, mensaje, _ ->
            alTerminar(exito, mensaje)
        }
    }

    private fun LeerYAjustar(uri: Uri): Bitmap? {
        val resolver = contexto.contentResolver

        val medidas = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, medidas) }
        if (medidas.outWidth <= 0 || medidas.outHeight <= 0) return null

        var reduccion = 1
        while (minOf(medidas.outWidth, medidas.outHeight) / (reduccion * 2) >= TAMANO_FOTO) {
            reduccion *= 2
        }
        val opciones = BitmapFactory.Options().apply { inSampleSize = reduccion }
        val original = resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opciones) }
            ?: return null

        val orientacion = resolver.openInputStream(uri)?.use {
            ExifInterface(it).getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
        } ?: ExifInterface.ORIENTATION_NORMAL
        val grados = when (orientacion) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90f
            ExifInterface.ORIENTATION_ROTATE_180 -> 180f
            ExifInterface.ORIENTATION_ROTATE_270 -> 270f
            else -> 0f
        }

        val escala = TAMANO_FOTO.toFloat() / maxOf(original.width, original.height)
        val matriz = Matrix().apply {
            postScale(escala, escala)
            postRotate(grados)
        }
        val girada = Bitmap.createBitmap(original, 0, 0, original.width, original.height, matriz, true)
        if (girada != original) original.recycle()

        val resultado = Bitmap.createBitmap(TAMANO_FOTO, TAMANO_FOTO, Bitmap.Config.ARGB_8888)
        val lienzo = Canvas(resultado)
        lienzo.drawColor(ContextCompat.getColor(contexto, R.color.vd_placeholder))
        lienzo.drawBitmap(
            girada,
            (TAMANO_FOTO - girada.width) / 2f,
            (TAMANO_FOTO - girada.height) / 2f,
            Paint(Paint.FILTER_BITMAP_FLAG)
        )
        girada.recycle()
        return resultado
    }
}
