package es.dam2.actividad2fragments

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomAdapter(
    private val dataSet: MutableList<Correo>,
    private val onItemClick: (Correo) -> Unit,
) : RecyclerView.Adapter<CustomAdapter.CustomViewHolder>() {
    /**
     * Provide a reference to the type of views that you are using
     * (custom ViewHolder)
     */
    class CustomViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val remitente: TextView
        val destinatario: TextView
        val cuerpo: TextView


        init {
            // Define click listener for the ViewHolder's View
            remitente = view.findViewById(R.id.txtRemitenteItemCorreo)
            destinatario = view.findViewById(R.id.txtDestinatarioItemCorreo)
            cuerpo = view.findViewById(R.id.txtCuerpoItemCorreo)
        }
    }

    // Create new views (invoked by the layout manager)
    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): CustomViewHolder {
        // Create a new view, which defines the UI of the list item
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.correo_item, viewGroup, false)

        return CustomViewHolder(view)
    }

    // Replace the contents of a view (invoked by the layout manager)
    override fun onBindViewHolder(customViewHolder: CustomViewHolder, position: Int) {

        // Get element from your dataset at this position and replace the
        // contents of the view with that element
        customViewHolder.remitente.text = String.format("De: ${dataSet[position].remitente}")
        customViewHolder.destinatario.text = String.format("Para: ${dataSet[position].destinatario}")
        customViewHolder.cuerpo.text = dataSet[position].cuerpo

        // Al hacer click en un item, se manda la posición de ese item, para poder cargarlo
        // luego desde RepositorioRutas.dataset
        customViewHolder.itemView.setOnClickListener {
            onItemClick(dataSet[customViewHolder.bindingAdapterPosition])
        }
    }

    // Return the size of your dataset (invoked by the layout manager)
    override fun getItemCount() = dataSet.size

}
