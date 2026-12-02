package com.example.pry_vital_dent_movil.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CalendarView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.example.pry_vital_dent_movil.R
import com.example.pry_vital_dent_movil.Adaptador.HoraAdaptador
import com.example.pry_vital_dent_movil.Modelo.DataDoctor
import com.example.pry_vital_dent_movil.Modelo.DataHora
import com.example.pry_vital_dent_movil.Presentador.clsAgendarCitaPresentador
import com.google.android.material.appbar.MaterialToolbar
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class clsAgendarCitaVista : AppCompatActivity() {

    companion object {
        // Opcional: id del doctor cuando se llega desde su perfil
        const val EXTRA_ID_DOCTOR = "ID_DOCTOR"

        // Opcional: motivo ya escrito cuando se llega desde "Tipos de brackets"
        const val EXTRA_MOTIVO = "MOTIVO"
    }

    private lateinit var presentador: clsAgendarCitaPresentador
    private lateinit var tbAgendarCita: MaterialToolbar
    private lateinit var actvDoctor: MaterialAutoCompleteTextView
    private lateinit var calCita: CalendarView
    private lateinit var tvHoraDisponible: TextView
    private lateinit var rvHoras: RecyclerView
    private lateinit var etMotivo: MaterialAutoCompleteTextView
    private lateinit var btnConfirmarCita: Button
    private lateinit var horaAdaptador: HoraAdaptador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agendar_cita)
        // Flecha de regreso del encabezado: hace lo mismo que el botón Atrás del celular
        findViewById<MaterialToolbar>(R.id.tbAgendarCita).setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        tbAgendarCita = findViewById(R.id.tbAgendarCita)
        actvDoctor = findViewById(R.id.actvDoctor)
        calCita = findViewById(R.id.calCita)
        tvHoraDisponible = findViewById(R.id.tvHoraDisponible)
        rvHoras = findViewById(R.id.rvHoras)
        etMotivo = findViewById(R.id.etMotivo)
        btnConfirmarCita = findViewById(R.id.btnConfirmarCita)

        tbAgendarCita.mostrarLogo()

        // No se pueden elegir días pasados
        calCita.minDate = System.currentTimeMillis() - 1000

        // 1. PRIMERO inicializamos el adaptador y lo asignamos al RecyclerView (ej. en cuadrícula de 3 o 4 columnas)
        horaAdaptador = HoraAdaptador(emptyList()) { horaSeleccionada ->
            presentador.SeleccionarHora(horaSeleccionada)
        }
        rvHoras.layoutManager = GridLayoutManager(this, 3) // O LinearLayoutManager si prefieres lista
        rvHoras.adapter = horaAdaptador

        // 2. HASTA DESPUÉS inicializamos el presentador y cargamos las fechas/horas
        presentador = clsAgendarCitaPresentador(this)
        presentador.AsignarDoctor(intent.getStringExtra(EXTRA_ID_DOCTOR) ?: "")
        presentador.CargarDoctores()

        // Si venimos de "Tipos de brackets" el motivo ya viene escrito, si no queda vacío
        val motivoRecibido = intent.getStringExtra(EXTRA_MOTIVO) ?: ""
        etMotivo.setText(motivoRecibido, false) // false = que no se abra la lista sola

        // Obtener la fecha actual por defecto al abrir
        val fechaActual = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(calCita.date))
        presentador.SeleccionarFecha(fechaActual)

        // Listener cuando el usuario cambia de fecha en el CalendarView
        calCita.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val fechaFormateada = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, month + 1, year)
            presentador.SeleccionarFecha(fechaFormateada)
        }

        // Clic en el botón para confirmar la cita
        btnConfirmarCita.setOnClickListener {
            val motivo = etMotivo.text.toString().trim()
            presentador.ClickConfirmarCita(motivo)
        }
    }

    fun MostrarDoctores(listaDoctores: List<DataDoctor>, idSeleccionado: String) {
        val opciones = listaDoctores.map { "${it.nombre} - ${it.especialidad}" }
        actvDoctor.setAdapter(ArrayAdapter(this, android.R.layout.simple_list_item_1, opciones))
        val posicion = listaDoctores.indexOfFirst { it.idDoctor == idSeleccionado }
        if (posicion >= 0) {
            actvDoctor.setText(opciones[posicion], false)
        }
        actvDoctor.setOnItemClickListener { _, _, posicionElegida, _ ->
            presentador.SeleccionarDoctor(listaDoctores[posicionElegida].idDoctor)
        }
    }

    fun MostrarFechaSeleccionada(fecha: String) {
        tvHoraDisponible.text = getString(R.string.hora_disponible_fecha, fecha)
    }

    fun MostrarHorariosDisponibles(listaHoras: List<DataHora>) {
        horaAdaptador.actualizarLista(listaHoras)
    }

    fun MostrarMensaje(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    fun IrACofirmacionCita() {
        val intent = Intent(this, clsMisCitasVista::class.java)
        startActivity(intent)
        finish()
    }
}
