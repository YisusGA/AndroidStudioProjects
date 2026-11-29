package es.dam2.actividadjuegos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomAdapter(
    private val dataSet: MutableList<Juego>,
    private val onItemClick: (Juego) -> Unit,
) : RecyclerView.Adapter<CustomAdapter.CustomViewHolder>() {
    /**
     * Provide a reference to the type of views that you are using
     * (custom ViewHolder)
     */
    class CustomViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imagen: ImageView
        val juego: TextView
        val jugadores: TextView
        val duracion: TextView
        val favorita: ImageView

        init {
            // Define click listener for the ViewHolder's View
            imagen = view.findViewById(R.id.imgCardJuego)
            juego = view.findViewById(R.id.txtCardJuego)
            jugadores = view.findViewById(R.id.txtDetalleJugadores)
            duracion = view.findViewById(R.id.txtDetalleDuracion)
            favorita = view.findViewById(R.id.imgCardFavorito)
        }
    }

    // Create new views (invoked by the layout manager)
    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): CustomViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.juego, viewGroup, false)

        return CustomViewHolder(view)
    }

    // Replace the contents of a view (invoked by the layout manager)
    override fun onBindViewHolder(customViewHolder: CustomViewHolder, position: Int) {

        // Get element from your dataset at this position and replace the
        // contents of the view with that element
        customViewHolder.imagen.setImageResource(dataSet[position].image)
        customViewHolder.juego.text = dataSet[position].juego
        customViewHolder.jugadores.text = String.format("${dataSet[position].jugadores} jug")
        customViewHolder.duracion.text = String.format("${dataSet[position].duracion} min")
        customViewHolder.favorita.setImageResource(if (dataSet[position].esFavorita) R.drawable.ic_favorito_on else R.drawable.ic_favorito_off)

        customViewHolder.favorita.setOnClickListener {
            dataSet[customViewHolder.bindingAdapterPosition].esFavorita = !dataSet[customViewHolder.bindingAdapterPosition].esFavorita
            notifyItemChanged(customViewHolder.bindingAdapterPosition)
        }

        customViewHolder.itemView.setOnClickListener {
            onItemClick(dataSet[customViewHolder.bindingAdapterPosition])
        }
    }

    // Return the size of your dataset (invoked by the layout manager)
    override fun getItemCount() = dataSet.size

}
