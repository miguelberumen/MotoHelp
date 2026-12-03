package com.cuvalles.motohelp.interfaz.componentes

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class ModeloConsejoVial(
    val titulo: String,
    val detalle: String
)

class FragmentoConsejosViales : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val contexto = requireContext()
        val listaConsejos = listOf(
            ModeloConsejoVial(
                titulo = "Revisión T-CLOCS antes de rodar",
                detalle = "Verifica llantas, controles, luces, aceite, chasis y parador lateral antes de cada salida."
            ),
            ModeloConsejoVial(
                titulo = "Frenado progresivo 70 / 30",
                detalle = "Aplica mayor presión progresiva en el freno delantero y estabiliza la moto con el trasero."
            ),
            ModeloConsejoVial(
                titulo = "Visibilidad en puntos ciegos",
                detalle = "Evita permanecer en los ángulos muertos de autos y camiones; usa luces bajas siempre encendidas."
            )
        )

        val recyclerView = RecyclerView(contexto).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            layoutManager = LinearLayoutManager(contexto)
            adapter = AdaptadorConsejosViales(listaConsejos)
            isNestedScrollingEnabled = false
        }

        return recyclerView
    }
}

class AdaptadorConsejosViales(
    private val consejos: List<ModeloConsejoVial>
) : RecyclerView.Adapter<AdaptadorConsejosViales.VistaConsejoHolder>() {

    class VistaConsejoHolder(
        val contenedor: LinearLayout,
        val textoTitulo: TextView,
        val textoDetalle: TextView
    ) : RecyclerView.ViewHolder(contenedor)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VistaConsejoHolder {
        val contexto = parent.context
        val densidad = contexto.resources.displayMetrics.density

        val fondoTarjeta = GradientDrawable().apply {
            setColor(Color.parseColor("#1E2229"))
            cornerRadius = 14 * densidad
            setStroke((1 * densidad).toInt(), Color.parseColor("#2C313A"))
        }

        val contenedor = LinearLayout(contexto).apply {
            orientation = LinearLayout.VERTICAL
            background = fondoTarjeta
            val margenVertical = (6 * densidad).toInt()
            val relleno = (14 * densidad).toInt()
            layoutParams = RecyclerView.LayoutParams(
                RecyclerView.LayoutParams.MATCH_PARENT,
                RecyclerView.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, margenVertical, 0, margenVertical)
            }
            setPadding(relleno, relleno, relleno, relleno)
        }

        val textoTitulo = TextView(contexto).apply {
            textSize = 15f
            setTextColor(Color.parseColor("#FF6B00"))
            setTypeface(typeface, android.graphics.Typeface.BOLD)
        }

        val textoDetalle = TextView(contexto).apply {
            textSize = 13f
            setTextColor(Color.parseColor("#F5F6F8"))
            setPadding(0, (4 * densidad).toInt(), 0, 0)
        }

        contenedor.addView(textoTitulo)
        contenedor.addView(textoDetalle)

        return VistaConsejoHolder(contenedor, textoTitulo, textoDetalle)
    }

    override fun onBindViewHolder(holder: VistaConsejoHolder, position: Int) {
        val item = consejos[position]
        holder.textoTitulo.text = item.titulo
        holder.textoDetalle.text = item.detalle
    }

    override fun getItemCount(): Int = consejos.size
}