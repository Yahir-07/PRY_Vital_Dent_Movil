package com.example.pry_vital_dent_movil.Vista

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentContainerView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.example.pry_vital_dent_movil.R
import com.example.pry_vital_dent_movil.Adaptador.TratamientoAdaptador
import com.example.pry_vital_dent_movil.Modelo.DataTratamiento
import com.example.pry_vital_dent_movil.Presentador.clsMisTratamientosPresentador
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class clsMisTratamientosVista : AppCompatActivity() {

    private lateinit var presentador: clsMisTratamientosPresentador
    private lateinit var tbTratamientos: MaterialToolbar
    private lateinit var tlTratamientos: TabLayout
    private lateinit var rvTratamientos: RecyclerView
    private lateinit var tvAvisoTratamientos: TextView
    private lateinit var btnAgregarTratamiento: MaterialButton
    private lateinit var fcvTiposBrackets: FragmentContainerView
    private lateinit var tratamientoAdaptador: TratamientoAdaptador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_tratamientos)

        tbTratamientos = findViewById(R.id.tbTratamientos)
        tlTratamientos = findViewById(R.id.tlTratamientos)
        rvTratamientos = findViewById(R.id.rvTratamientos)
        tvAvisoTratamientos = findViewById(R.id.tvAvisoTratamientos)
        btnAgregarTratamiento = findViewById(R.id.btnAgregarTratamiento)
        fcvTiposBrackets = findViewById(R.id.fcvTiposBrackets)

        // 1. PRIMERO inicializamos el adaptador y lo configuramos en el RecyclerView
        tratamientoAdaptador = TratamientoAdaptador(emptyList()) { tratamientoSeleccionado ->
            presentador.ClickTratamiento(tratamientoSeleccionado)
        }
        rvTratamientos.layoutManager = LinearLayoutManager(this)
        rvTratamientos.adapter = tratamientoAdaptador

        // 2. HASTA DESPUÉS inicializamos el presentador y cargamos los datos
        presentador = clsMisTratamientosPresentador(this)
        presentador.CargarTratamientosEnCurso()

        // Listener para las pestañas (En curso / Finalizados)
        tlTratamientos.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> presentador.CargarTratamientosEnCurso()
                    1 -> presentador.CargarTratamientosFinalizados()
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })

        // Botón "Agregar tratamiento": cambia entre la lista y los tipos de brackets (abajo del botón)
        btnAgregarTratamiento.setOnClickListener {
            presentador.ClickAgregarTratamiento()
        }

        configurarBarraInferior(2) // Barra inferior (Tratamientos = posición 2), está en NavegacionHelper.kt
    }

    fun MostrarListaTratamientos(lista: List<DataTratamiento>) {
        tratamientoAdaptador.actualizarLista(lista)
    }

    fun MostrarAviso(mensaje: String) {
        tvAvisoTratamientos.text = mensaje
    }

    // Los tipos de brackets (el Fragment del contenedor) aparecen en lugar de la lista
    fun MostrarTiposBrackets() {
        rvTratamientos.visibility = View.GONE
        fcvTiposBrackets.visibility = View.VISIBLE
        (supportFragmentManager.findFragmentById(R.id.fcvTiposBrackets) as? clsTipoBracketsVista)?.Recargar()
    }

    fun MostrarLista() {
        fcvTiposBrackets.visibility = View.GONE
        rvTratamientos.visibility = View.VISIBLE
    }

    fun CambiarTextoBoton(texto: String) {
        btnAgregarTratamiento.text = texto
    }

    fun IrADetalleTratamiento(idTratamiento: String) {
        val intent = Intent(this, clsAvanceTratamientoVista::class.java)
        intent.putExtra(clsAvanceTratamientoVista.EXTRA_ID_TRATAMIENTO, idTratamiento)
        startActivity(intent)
    }
}

// Lógica: muestra la lista de tratamientos por pestaña y, abajo del botón, el contenedor con los tipos de brackets que aparece en lugar de la lista cuando el presentador lo indica.
