package com.example.pry_vital_dent_movil.Adaptador

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.pry_vital_dent_movil.Modelo.DataCita
import com.example.pry_vital_dent_movil.R

class MisCitasAdaptador(
    private var listaCitas: List<DataCita>,
    private val onSeleccionarCita: (DataCita) -> Unit
) : RecyclerView.Adapter<MisCitasAdaptador.CitaViewHolder>() {

    class CitaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivCitaIcono: ImageView = view.findViewById(R.id.ivCitaIcono)
        val tvCitaTitulo: TextView = view.findViewById(R.id.tvCitaTitulo)
        val tvCitaDetalle: TextView = view.findViewById(R.id.tvCitaDetalle)
        val tvCitaEstado: TextView = view.findViewById(R.id.tvCitaEstado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CitaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cita, parent, false)
        return CitaViewHolder(view)
    }

    override fun onBindViewHolder(holder: CitaViewHolder, position: Int) {
        val cita = listaCitas[position]

        holder.tvCitaTitulo.text = cita.motivo
        holder.tvCitaDetalle.text = cita.detalleFecha
        holder.tvCitaEstado.text = cita.estado
        aplicarColorEstado(holder.tvCitaEstado, cita.estado)

        holder.itemView.setOnClickListener {
            onSeleccionarCita(cita)
        }
    }

    // Verde = confirmada, amarillo = pendiente, rojo = cancelada, azul = atendida
    private fun aplicarColorEstado(tvEstado: TextView, estado: String) {
        val texto = estado.trim().lowercase()
        val (fondo, colorTexto) = when {
            texto.startsWith("cancel") -> R.drawable.bg_estado_cita_cancelada to R.color.vd_cita_texto
            texto.startsWith("pendiente") || texto == "registrada" ->
                R.drawable.bg_estado_cita_pendiente to R.color.vd_cita_pendiente_texto
            texto.startsWith("confirmada") -> R.drawable.bg_estado_cita_confirmada to R.color.vd_cita_texto
            texto.startsWith("atendida") -> R.drawable.bg_estado_cita_atendida to R.color.vd_cita_texto
            else -> R.drawable.bg_estado to R.color.vd_texto_primario
        }
        tvEstado.setBackgroundResource(fondo)
        tvEstado.setTextColor(ContextCompat.getColor(tvEstado.context, colorTexto))
    }

    override fun getItemCount(): Int = listaCitas.size

    fun actualizarLista(nuevaLista: List<DataCita>) {
        listaCitas = nuevaLista
        notifyDataSetChanged()
    }
}