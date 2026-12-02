package com.example.pry_vital_dent_movil.Vista

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.pry_vital_dent_movil.R
import com.example.pry_vital_dent_movil.Presentador.clsDetalleHistorialPresentador
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.card.MaterialCardView

class clsDetalleHistorialVista : AppCompatActivity() {

    companion object {
        const val EXTRA_ID_HISTORIAL = "ID_HISTORIAL"
    }

    private lateinit var presentador: clsDetalleHistorialPresentador
    private lateinit var tbDetalleHistorial: MaterialToolbar
    private lateinit var tvAvisoError: TextView
    private lateinit var cvReceta: MaterialCardView
    private lateinit var ivLogoReceta: ImageView
    private lateinit var tvFechaReceta: TextView
    private lateinit var tvFolioReceta: TextView
    private lateinit var tvMedico: TextView
    private lateinit var tvEspecialidad: TextView
    private lateinit var tvDiagnostico: TextView
    private lateinit var tvObservaciones: TextView
    private lateinit var llFilaSeguimiento: LinearLayout
    private lateinit var tvSeguimiento: TextView
    private lateinit var llReceta: LinearLayout
    private lateinit var llMedicamentos: LinearLayout
    private lateinit var tvIndicaciones: TextView
    private lateinit var tvSinReceta: TextView
    private lateinit var tvFirmaDoctor: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_historial)

        tbDetalleHistorial = findViewById(R.id.tbDetalleHistorial)
        tvAvisoError = findViewById(R.id.tvAvisoError)
        cvReceta = findViewById(R.id.cvReceta)
        ivLogoReceta = findViewById(R.id.ivLogoReceta)
        tvFechaReceta = findViewById(R.id.tvFechaReceta)
        tvFolioReceta = findViewById(R.id.tvFolioReceta)
        tvMedico = findViewById(R.id.tvMedico)
        tvEspecialidad = findViewById(R.id.tvEspecialidad)
        tvDiagnostico = findViewById(R.id.tvDiagnostico)
        tvObservaciones = findViewById(R.id.tvObservaciones)
        llFilaSeguimiento = findViewById(R.id.llFilaSeguimiento)
        tvSeguimiento = findViewById(R.id.tvSeguimiento)
        llReceta = findViewById(R.id.llReceta)
        llMedicamentos = findViewById(R.id.llMedicamentos)
        tvIndicaciones = findViewById(R.id.tvIndicaciones)
        tvSinReceta = findViewById(R.id.tvSinReceta)
        tvFirmaDoctor = findViewById(R.id.tvFirmaDoctor)

        tbDetalleHistorial.setNavigationOnClickListener { finish() }

        val idHistorial = intent.getStringExtra(EXTRA_ID_HISTORIAL) ?: ""

        presentador = clsDetalleHistorialPresentador(this)
        presentador.CargarDetalle(idHistorial)
    }

    fun MostrarLogo(urlLogo: String?) {
        ivLogoReceta.cargarImagen(urlLogo, R.drawable.img_logo_vital_dent)
    }

    fun MostrarFecha(fecha: String) {
        tbDetalleHistorial.subtitle = fecha
        tvFechaReceta.text = fecha
        tvAvisoError.visibility = View.GONE
        cvReceta.visibility = View.VISIBLE
    }

    fun MostrarConsulta(doctor: String, especialidad: String, diagnostico: String, observaciones: String) {
        tvMedico.text = doctor
        tvEspecialidad.text = especialidad
        tvDiagnostico.text = diagnostico
        tvObservaciones.text = observaciones
    }

    fun MostrarSeguimiento(seguimiento: String) {
        tvSeguimiento.text = seguimiento
        llFilaSeguimiento.visibility = View.VISIBLE
    }

    fun OcultarSeguimiento() {
        llFilaSeguimiento.visibility = View.GONE
    }

    fun LimpiarMedicamentos() {
        llMedicamentos.removeAllViews()
    }

    fun AgregarMedicamento(nombre: String, indicacion: String) {
        val renglon = LayoutInflater.from(this).inflate(R.layout.item_medicamento, llMedicamentos, false)

        val tvNombre = renglon.findViewById<TextView>(R.id.tvMedicamentoNombre)
        val tvIndicacion = renglon.findViewById<TextView>(R.id.tvMedicamentoIndicacion)

        tvNombre.text = nombre
        tvIndicacion.text = indicacion

        if (indicacion.isBlank()) {
            tvIndicacion.visibility = View.GONE
        }

        llMedicamentos.addView(renglon)
    }

    fun MostrarReceta(folio: String, indicaciones: String) {
        if (folio.isBlank()) {
            tvFolioReceta.visibility = View.GONE
        } else {
            tvFolioReceta.text = getString(R.string.detalle_historial_folio, folio)
            tvFolioReceta.visibility = View.VISIBLE
        }

        tvIndicaciones.text = indicaciones
        llReceta.visibility = View.VISIBLE
        tvSinReceta.visibility = View.GONE
    }

    fun MostrarSinReceta() {
        tvFolioReceta.visibility = View.GONE
        llReceta.visibility = View.GONE
        tvSinReceta.visibility = View.VISIBLE
    }

    fun MostrarFirma(doctor: String) {
        tvFirmaDoctor.text = doctor
    }

    fun MostrarError(mensaje: String) {
        tvAvisoError.text = mensaje
        tvAvisoError.visibility = View.VISIBLE
        cvReceta.visibility = View.GONE
    }
}

