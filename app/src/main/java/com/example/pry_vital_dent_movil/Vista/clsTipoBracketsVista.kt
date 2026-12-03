package com.example.pry_vital_dent_movil.Vista

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Space
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.tabs.TabLayout
import com.example.pry_vital_dent_movil.R
import com.example.pry_vital_dent_movil.Modelo.DataCatalogo
import com.example.pry_vital_dent_movil.Presentador.clsTipoBracketsPresentador

// Fragment dentro de Mis tratamientos. Las tarjetas salen del Catálogo que el admin edita en la web.
class clsTipoBracketsVista : Fragment(R.layout.fragment_tipos_brackets) {
    private lateinit var presentador: clsTipoBracketsPresentador
    private lateinit var tlFiltroCatalogo: TabLayout
    private lateinit var tvCatalogoAviso: TextView
    private lateinit var llCatalogo: LinearLayout
    private var filtrosActuales: List<String>? = null

    private val alCambiarFiltro = object : TabLayout.OnTabSelectedListener {
        override fun onTabSelected(tab: TabLayout.Tab?) {
            tab?.position?.let { presentador.FiltrarCatalogo(it) }
        }
        override fun onTabUnselected(tab: TabLayout.Tab?) {}
        override fun onTabReselected(tab: TabLayout.Tab?) {}
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tlFiltroCatalogo = view.findViewById(R.id.tlFiltroCatalogo)
        tvCatalogoAviso = view.findViewById(R.id.tvCatalogoAviso)
        llCatalogo = view.findViewById(R.id.llCatalogo)

        presentador = clsTipoBracketsPresentador(this)
    }

    // Se recarga cada vez que se vuelve a la pantalla, así aparecen los cambios del admin
    override fun onResume() {
        super.onResume()
        presentador.CargarCatalogo()
    }

    // Mis tratamientos la llama cada vez que muestra el catálogo
    fun Recargar() {
        if (isAdded && view != null) presentador.CargarCatalogo()
    }

    fun MostrarMensaje(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    fun MostrarAviso(mensaje: String) {
        llCatalogo.removeAllViews()
        tvCatalogoAviso.text = mensaje
        tvCatalogoAviso.visibility = View.VISIBLE
    }

    fun MostrarFiltros(especialidades: List<String>, seleccionada: Int) {
        if (especialidades == filtrosActuales && tlFiltroCatalogo.selectedTabPosition == seleccionada) return
        filtrosActuales = especialidades
        tlFiltroCatalogo.removeOnTabSelectedListener(alCambiarFiltro)
        tlFiltroCatalogo.removeAllTabs()
        tlFiltroCatalogo.addTab(tlFiltroCatalogo.newTab().setText(R.string.filtro_todos))
        especialidades.forEach { tlFiltroCatalogo.addTab(tlFiltroCatalogo.newTab().setText(it)) }
        tlFiltroCatalogo.getTabAt(seleccionada)?.select()
        tlFiltroCatalogo.visibility = if (especialidades.size > 1) View.VISIBLE else View.GONE
        tlFiltroCatalogo.addOnTabSelectedListener(alCambiarFiltro)
    }

    // Dos tarjetas por fila; en cada fila las dos miden lo mismo (height match_parent en item_catalogo)
    fun MostrarCatalogo(lista: List<DataCatalogo>, mostrarEspecialidad: Boolean) {
        llCatalogo.removeAllViews()
        if (lista.isEmpty()) {
            MostrarAviso(getString(R.string.catalogo_vacio))
            return
        }
        tvCatalogoAviso.visibility = View.GONE

        val separacion = resources.getDimensionPixelSize(R.dimen.vd_espacio_m)
        lista.chunked(2).forEachIndexed { numFila, par ->
            val fila = LinearLayout(requireContext())
            fila.orientation = LinearLayout.HORIZONTAL
            val parametrosFila = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
            if (numFila > 0) parametrosFila.topMargin = separacion
            fila.layoutParams = parametrosFila

            par.forEachIndexed { columna, tratamiento ->
                val tarjeta = CrearTarjeta(fila, tratamiento, mostrarEspecialidad)
                if (columna == 1) (tarjeta.layoutParams as LinearLayout.LayoutParams).marginStart = separacion
                fila.addView(tarjeta)
            }
            if (par.size == 1) {
                // Mismo alto que la tarjeta; con otro alto la fila se encoge y la tarjeta no se ve
                val hueco = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
                hueco.marginStart = separacion
                fila.addView(Space(requireContext()), hueco)
            }
            llCatalogo.addView(fila)
        }
    }

    fun IrAAgendarValoracion(motivo: String) {
        val intent = Intent(requireContext(), clsAgendarCitaVista::class.java)
        intent.putExtra(clsAgendarCitaVista.EXTRA_MOTIVO, motivo)
        startActivity(intent)
    }

    private fun CrearTarjeta(fila: LinearLayout, tratamiento: DataCatalogo, mostrarEspecialidad: Boolean): View {
        val tarjeta = layoutInflater.inflate(R.layout.item_catalogo, fila, false)
        val ivImagen: ImageView = tarjeta.findViewById(R.id.ivCatalogoImagen)
        val tvEtiqueta: TextView = tarjeta.findViewById(R.id.tvCatalogoEtiqueta)
        val tvNombre: TextView = tarjeta.findViewById(R.id.tvCatalogoNombre)
        val tvDescripcion: TextView = tarjeta.findViewById(R.id.tvCatalogoDescripcion)
        val tvPrecio: TextView = tarjeta.findViewById(R.id.tvCatalogoPrecio)
        val tvVerCaracteristicas: TextView = tarjeta.findViewById(R.id.tvCatalogoVerCaracteristicas)
        val tvCaracteristicas: TextView = tarjeta.findViewById(R.id.tvCatalogoCaracteristicas)
        val btnSolicitar: MaterialButton = tarjeta.findViewById(R.id.btnCatalogoSolicitarValoracion)

        ivImagen.cargarImagen(tratamiento.imagen, R.drawable.bg_placeholder)

        val etiqueta = listOfNotNull(tratamiento.especialidad.takeIf { mostrarEspecialidad }, tratamiento.categoria)
            .filter { it.isNotBlank() }
            .joinToString(" · ")
        tvEtiqueta.text = etiqueta
        tvEtiqueta.visibility = if (etiqueta.isEmpty()) View.GONE else View.VISIBLE

        tvNombre.text = tratamiento.nombre
        tvDescripcion.text = tratamiento.descripcion.orEmpty()
        tvDescripcion.visibility = if (tratamiento.descripcion.isNullOrBlank()) View.GONE else View.VISIBLE
        tvPrecio.text = tratamiento.precio?.let { getString(R.string.catalogo_precio_desde, it) }
            ?: getString(R.string.catalogo_precio_valoracion)

        val caracteristicas = tratamiento.caracteristicas.orEmpty()
        tvCaracteristicas.text = caracteristicas.joinToString("\n") { "• $it" }
        tvVerCaracteristicas.visibility = if (caracteristicas.isEmpty()) View.GONE else View.VISIBLE
        tvVerCaracteristicas.setOnClickListener {
            val mostrar = presentador.ClickVerCaracteristicas(tvCaracteristicas.visibility == View.VISIBLE)
            tvCaracteristicas.visibility = if (mostrar) View.VISIBLE else View.GONE
            tvVerCaracteristicas.setText(if (mostrar) R.string.catalogo_ocultar_caracteristicas else R.string.accion_ver_caracteristicas)
        }

        btnSolicitar.setOnClickListener { presentador.ClickSolicitarValoracion(tratamiento.nombre) }
        return tarjeta
    }
}

// Lógica: pide el catálogo a la API, arma una pestaña por especialidad y dos tarjetas por fila;
// "Solicitar valoración" lleva a Agendar cita con el nombre del tratamiento como motivo.
