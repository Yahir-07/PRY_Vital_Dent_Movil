package com.example.pry_vital_dent_movil.Vista

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.example.pry_vital_dent_movil.R
import com.example.pry_vital_dent_movil.Adaptador.DoctorCompactoAdaptador
import com.example.pry_vital_dent_movil.Modelo.DataDoctorCompacto
import com.example.pry_vital_dent_movil.Presentador.clsPerfilDoctorPresentador
import com.google.android.material.appbar.MaterialToolbar

class clsPerfilDoctorVista : AppCompatActivity() {

    companion object {
        // Id del doctor que se abre desde "Nuestros doctores" (vacío = el primero)
        const val EXTRA_ID_DOCTOR = "ID_DOCTOR"
    }

    private lateinit var presentador: clsPerfilDoctorPresentador
    private lateinit var tbPerfilDoctor: MaterialToolbar
    private lateinit var cvPerfilDoctor: MaterialCardView
    private lateinit var tvDoctorIniciales: TextView
    private lateinit var ivDoctorFoto: ImageView
    private lateinit var tvDoctorNombre: TextView
    private lateinit var tvDoctorEspecialidad: TextView
    private lateinit var tvDoctorClinica: TextView
    private lateinit var tvDoctorCedula: TextView
    private lateinit var tvDoctorDescripcion: TextView
    private lateinit var btnAgendarConDoctor: MaterialButton
    private lateinit var btnLlamarConsultorio: MaterialButton
    private lateinit var rvOtrosDoctores: RecyclerView
    private lateinit var doctorCompactoAdaptador: DoctorCompactoAdaptador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil_doctor)
        // Flecha de regreso del encabezado: hace lo mismo que el botón Atrás del celular
        findViewById<MaterialToolbar>(R.id.tbPerfilDoctor).setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        tbPerfilDoctor = findViewById(R.id.tbPerfilDoctor)
        cvPerfilDoctor = findViewById(R.id.cvPerfilDoctor)
        tvDoctorIniciales = findViewById(R.id.tvDoctorIniciales)
        ivDoctorFoto = findViewById(R.id.ivDoctorFoto)
        tvDoctorNombre = findViewById(R.id.tvDoctorNombre)
        tvDoctorEspecialidad = findViewById(R.id.tvDoctorEspecialidad)
        tvDoctorClinica = findViewById(R.id.tvDoctorClinica)
        tvDoctorCedula = findViewById(R.id.tvDoctorCedula)
        tvDoctorDescripcion = findViewById(R.id.tvDoctorDescripcion)
        btnAgendarConDoctor = findViewById(R.id.btnAgendarConDoctor)
        btnLlamarConsultorio = findViewById(R.id.btnLlamarConsultorio)
        rvOtrosDoctores = findViewById(R.id.rvOtrosDoctores)

        // 1. PRIMERO inicializamos el adaptador y lo asignamos al RecyclerView
        doctorCompactoAdaptador = DoctorCompactoAdaptador(emptyList()) { doctorSeleccionado ->
            presentador.SeleccionarOtroDoctor(doctorSeleccionado)
        }
        rvOtrosDoctores.layoutManager = LinearLayoutManager(this)
        rvOtrosDoctores.adapter = doctorCompactoAdaptador

        // 2. HASTA DESPUÉS inicializamos el presentador y cargamos los datos
        presentador = clsPerfilDoctorPresentador(this)
        presentador.CargarDatosDoctor(intent.getStringExtra(EXTRA_ID_DOCTOR) ?: "")

        btnAgendarConDoctor.setOnClickListener {
            presentador.ClickAgendarCita()
        }

        btnLlamarConsultorio.setOnClickListener {
            presentador.ClickLlamarConsultorio()
        }
    }

    fun MostrarDetalles(iniciales: String, nombre: String, especialidad: String, clinica: String, cedula: String, descripcion: String) {
        tvDoctorIniciales.text = iniciales
        tvDoctorNombre.text = nombre
        tvDoctorEspecialidad.text = especialidad
        tvDoctorClinica.text = clinica
        tvDoctorCedula.text = cedula
        tvDoctorDescripcion.text = descripcion
    }

    fun MostrarFoto(url: String?) {
        ivDoctorFoto.mostrarFotoDoctor(url)
    }

    fun MostrarOtrosDoctores(lista: List<DataDoctorCompacto>) {
        doctorCompactoAdaptador.actualizarLista(lista)
    }

    fun MostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    fun IrAAgendarCita(idDoctor: String) {
        val intent = Intent(this, clsAgendarCitaVista::class.java)
        intent.putExtra(clsAgendarCitaVista.EXTRA_ID_DOCTOR, idDoctor)
        startActivity(intent)
    }
    fun LlamarConsultorio(telefono: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$telefono"))
        startActivity(intent)
    }
}
