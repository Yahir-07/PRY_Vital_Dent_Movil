package com.example.pry_vital_dent_movil.Vista

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.doOnLayout
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.tabs.TabLayout
import com.example.pry_vital_dent_movil.R
import com.example.pry_vital_dent_movil.Presentador.clsTipoBracketsPresentador

// Es un Fragment (una pantalla que vive dentro de otra): se muestra dentro de Mis tratamientos,
// abajo del botón "Agregar tratamiento". Fragment(R.layout...) le dice qué diseño va a usar.
class clsTipoBracketsVista : Fragment(R.layout.fragment_tipos_brackets) {
    private lateinit var presentador: clsTipoBracketsPresentador
    private lateinit var tlFiltroBrackets: TabLayout
    private lateinit var cvBracketsMetalicos: MaterialCardView
    private lateinit var tvVerCaracteristicasMetalicos: TextView
    private lateinit var tvCaracteristicasMetalicos: TextView
    private lateinit var btnSolicitarValoracionMetalicos: MaterialButton
    private lateinit var cvBracketsCeramicos: MaterialCardView
    private lateinit var tvVerCaracteristicasCeramicos: TextView
    private lateinit var tvCaracteristicasCeramicos: TextView
    private lateinit var btnSolicitarValoracionCeramicos: MaterialButton
    private lateinit var cvBracketsZafiro: MaterialCardView
    private lateinit var tvVerCaracteristicasZafiro: TextView
    private lateinit var tvCaracteristicasZafiro: TextView
    private lateinit var btnSolicitarValoracionZafiro: MaterialButton
    private lateinit var cvBracketsAutoligables: MaterialCardView
    private lateinit var tvVerCaracteristicasAutoligables: TextView
    private lateinit var tvCaracteristicasAutoligables: TextView
    private lateinit var btnSolicitarValoracionAutoligables: MaterialButton
    private lateinit var ivBracketsMetalicos: ImageView
    private lateinit var ivBracketsCeramicos: ImageView
    private lateinit var ivBracketsZafiro: ImageView
    private lateinit var ivBracketsAutoligables: ImageView

    // En un Fragment esto es lo mismo que el onCreate de una Activity:
    // aquí ya existe el diseño (view) y se buscan sus partes con view.findViewById
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tlFiltroBrackets = view.findViewById(R.id.tlFiltroBrackets)

        cvBracketsMetalicos = view.findViewById(R.id.cvBracketsMetalicos)
        tvVerCaracteristicasMetalicos = view.findViewById(R.id.tvVerCaracteristicasMetalicos)
        tvCaracteristicasMetalicos = view.findViewById(R.id.tvCaracteristicasMetalicos)
        btnSolicitarValoracionMetalicos = view.findViewById(R.id.btnSolicitarValoracionMetalicos)

        cvBracketsCeramicos = view.findViewById(R.id.cvBracketsCeramicos)
        tvVerCaracteristicasCeramicos = view.findViewById(R.id.tvVerCaracteristicasCeramicos)
        tvCaracteristicasCeramicos = view.findViewById(R.id.tvCaracteristicasCeramicos)
        btnSolicitarValoracionCeramicos = view.findViewById(R.id.btnSolicitarValoracionCeramicos)

        cvBracketsZafiro = view.findViewById(R.id.cvBracketsZafiro)
        tvVerCaracteristicasZafiro = view.findViewById(R.id.tvVerCaracteristicasZafiro)
        tvCaracteristicasZafiro = view.findViewById(R.id.tvCaracteristicasZafiro)
        btnSolicitarValoracionZafiro = view.findViewById(R.id.btnSolicitarValoracionZafiro)

        cvBracketsAutoligables = view.findViewById(R.id.cvBracketsAutoligables)
        tvVerCaracteristicasAutoligables = view.findViewById(R.id.tvVerCaracteristicasAutoligables)
        tvCaracteristicasAutoligables = view.findViewById(R.id.tvCaracteristicasAutoligables)
        btnSolicitarValoracionAutoligables = view.findViewById(R.id.btnSolicitarValoracionAutoligables)

        ivBracketsMetalicos = view.findViewById(R.id.ivBracketsMetalicos)
        ivBracketsCeramicos = view.findViewById(R.id.ivBracketsCeramicos)
        ivBracketsZafiro = view.findViewById(R.id.ivBracketsZafiro)
        ivBracketsAutoligables = view.findViewById(R.id.ivBracketsAutoligables)

        presentador = clsTipoBracketsPresentador(this)
        presentador.CargarImagenes()

        tvVerCaracteristicasMetalicos.setOnClickListener {
            val oculto = tvCaracteristicasMetalicos.visibility == View.GONE
            val mostrar = presentador.ClickVerCaracteristicas(!oculto)
            tvCaracteristicasMetalicos.visibility = if (mostrar) View.VISIBLE else View.GONE
            tvVerCaracteristicasMetalicos.text = if (mostrar) "Ocultar características" else "Ver características"
            IgualarAlturas()
        }

        tvVerCaracteristicasCeramicos.setOnClickListener {
            val oculto = tvCaracteristicasCeramicos.visibility == View.GONE
            val mostrar = presentador.ClickVerCaracteristicas(!oculto)
            tvCaracteristicasCeramicos.visibility = if (mostrar) View.VISIBLE else View.GONE
            tvVerCaracteristicasCeramicos.text = if (mostrar) "Ocultar características" else "Ver características"
            IgualarAlturas()
        }

        tvVerCaracteristicasZafiro.setOnClickListener {
            val oculto = tvCaracteristicasZafiro.visibility == View.GONE
            val mostrar = presentador.ClickVerCaracteristicas(!oculto)
            tvCaracteristicasZafiro.visibility = if (mostrar) View.VISIBLE else View.GONE
            tvVerCaracteristicasZafiro.text = if (mostrar) "Ocultar características" else "Ver características"
            IgualarAlturas()
        }

        tvVerCaracteristicasAutoligables.setOnClickListener {
            val oculto = tvCaracteristicasAutoligables.visibility == View.GONE
            val mostrar = presentador.ClickVerCaracteristicas(!oculto)
            tvCaracteristicasAutoligables.visibility = if (mostrar) View.VISIBLE else View.GONE
            tvVerCaracteristicasAutoligables.text = if (mostrar) "Ocultar características" else "Ver características"
            IgualarAlturas()
        }

        btnSolicitarValoracionMetalicos.setOnClickListener { presentador.ClickSolicitarValoracion("Brackets Metálicos") }
        btnSolicitarValoracionCeramicos.setOnClickListener { presentador.ClickSolicitarValoracion("Brackets Cerámicos") }
        btnSolicitarValoracionZafiro.setOnClickListener { presentador.ClickSolicitarValoracion("Brackets de Zafiro") }
        btnSolicitarValoracionAutoligables.setOnClickListener { presentador.ClickSolicitarValoracion("Brackets Autoligables") }

        // Filtros por pestañas (Todos, Estéticos, Clásicos)
        tlFiltroBrackets.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.position?.let { presentador.FiltrarBrackets(it) }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })

        IgualarAlturas()
    }

    // requireContext() es la pantalla que contiene a este Fragment (Mis tratamientos)
    fun MostrarMensaje(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    fun MostrarFiltroTodos() {
        cvBracketsMetalicos.visibility = View.VISIBLE
        cvBracketsCeramicos.visibility = View.VISIBLE
        cvBracketsZafiro.visibility = View.VISIBLE
        cvBracketsAutoligables.visibility = View.VISIBLE
        IgualarAlturas()
    }

    fun MostrarFiltroEsteticos() {
        cvBracketsMetalicos.visibility = View.GONE
        cvBracketsCeramicos.visibility = View.VISIBLE
        cvBracketsZafiro.visibility = View.VISIBLE
        cvBracketsAutoligables.visibility = View.VISIBLE
        IgualarAlturas()
    }

    fun MostrarFiltroClasicos() {
        cvBracketsMetalicos.visibility = View.VISIBLE
        cvBracketsCeramicos.visibility = View.GONE
        cvBracketsZafiro.visibility = View.GONE
        cvBracketsAutoligables.visibility = View.GONE
        IgualarAlturas()
    }

    fun IrAAgendarValoracion(motivo: String) {
        val intent = Intent(requireContext(), clsAgendarCitaVista::class.java)
        intent.putExtra(clsAgendarCitaVista.EXTRA_MOTIVO, motivo) // le pasamos el motivo a Agendar cita
        startActivity(intent)
    }

    fun MostrarImagenes(urlMetalicos: String?, urlCeramicos: String?, urlZafiro: String?, urlAutoligables: String?) {
        ivBracketsMetalicos.cargarImagen(urlMetalicos, R.drawable.img_brackets_metalicos)
        ivBracketsCeramicos.cargarImagen(urlCeramicos, R.drawable.img_brackets_ceramicos)
        ivBracketsZafiro.cargarImagen(urlZafiro, R.drawable.img_brackets_zafiro)
        ivBracketsAutoligables.cargarImagen(urlAutoligables, R.drawable.img_brackets_autoligables)
    }

    // Hace que todas las tarjetas visibles midan lo mismo que la más alta,
    // así los botones "Solicitar valoración" quedan todos a la misma altura
    // (el <Space> del XML empuja el botón hasta abajo de cada tarjeta).
    // doOnLayout espera a que la pantalla ya esté acomodada, porque antes de eso las tarjetas todavía no tienen ancho y se miden mal.
    private fun IgualarAlturas() {
        requireView().doOnLayout {
            val tarjetas = listOf(cvBracketsMetalicos, cvBracketsCeramicos, cvBracketsZafiro, cvBracketsAutoligables)
            val visibles = tarjetas.filter { it.visibility == View.VISIBLE }

            // Lo de adentro de cada tarjeta (su LinearLayout) es lo que se estira
            val contenidos = visibles.map { it.getChildAt(0) }

            // 1. Se mide la altura real de cada una (primero se le quita la altura mínima de antes)
            var altoMayor = 0
            for (contenido in contenidos) {
                contenido.minimumHeight = 0
                contenido.measure(
                    View.MeasureSpec.makeMeasureSpec(contenido.width, View.MeasureSpec.EXACTLY),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
                )
                if (contenido.measuredHeight > altoMayor) {
                    altoMayor = contenido.measuredHeight
                }
            }

            // 2. Todas toman la altura de la más alta
            for (contenido in contenidos) {
                contenido.minimumHeight = altoMayor
            }
        }
    }
}

// Lógica: muestra las tarjetas de brackets dentro de Mis tratamientos; filtra por pestaña, abre y cierra las características y "Solicitar valoración" lleva a Agendar cita con el motivo escrito.
