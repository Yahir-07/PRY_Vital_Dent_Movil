package com.example.pry_vital_dent_movil.Presentador

import com.example.pry_vital_dent_movil.Modelo.DataCatalogo
import com.example.pry_vital_dent_movil.Modelo.clsTipoBracketsModelo
import com.example.pry_vital_dent_movil.Vista.clsTipoBracketsVista

class clsTipoBracketsPresentador(private val vista: clsTipoBracketsVista) {

    private val modelo = clsTipoBracketsModelo(vista.requireContext())
    private var catalogo: List<DataCatalogo> = emptyList()
    private var especialidades: List<String> = emptyList()
    private var filtro: String? = null

    fun CargarCatalogo() {
        modelo.ObtenerCatalogo { exito, mensaje, lista ->
            if (!vista.isAdded) return@ObtenerCatalogo
            if (!exito) {
                if (catalogo.isEmpty()) vista.MostrarAviso(mensaje)
                return@ObtenerCatalogo
            }
            catalogo = lista
            especialidades = modelo.ObtenerEspecialidades(lista)
            val posicion = filtro?.let { especialidades.indexOf(it) } ?: -1
            if (posicion < 0) filtro = null
            vista.MostrarFiltros(especialidades, posicion + 1)
            MostrarFiltrado()
        }
    }

    // Pestaña 0 = Todos; las demás son las especialidades en el orden del catálogo.
    // Muestra lo que ya hay y vuelve a pedir el catálogo por si el admin lo cambió.
    fun FiltrarCatalogo(posicionTab: Int) {
        filtro = especialidades.getOrNull(posicionTab - 1)
        MostrarFiltrado()
        CargarCatalogo()
    }

    fun ClickVerCaracteristicas(estanVisibles: Boolean): Boolean {
        return !estanVisibles
    }

    fun ClickSolicitarValoracion(tratamiento: String) {
        val motivo = modelo.ArmarMotivoValoracion(tratamiento)
        vista.IrAAgendarValoracion(motivo)
    }

    private fun MostrarFiltrado() {
        val lista = modelo.Filtrar(catalogo, filtro)
        vista.MostrarCatalogo(lista, filtro == null && especialidades.size > 1)
    }
}
