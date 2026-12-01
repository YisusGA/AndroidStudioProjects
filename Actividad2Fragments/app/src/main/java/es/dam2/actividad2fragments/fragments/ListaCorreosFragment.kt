package es.dam2.actividad2fragments.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import es.dam2.actividad2fragments.Correo
import es.dam2.actividad2fragments.CustomAdapter
import es.dam2.actividad2fragments.Listener
import es.dam2.actividad2fragments.R

class ListaCorreosFragment : Fragment() {
    private lateinit var customAdapter: CustomAdapter
    var listener: Listener? = null
    private lateinit var dataset: MutableList<Correo>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_lista_correos, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        customAdapter = CustomAdapter(dataset) { correo ->
            listener?.onCorreoSeleccionado(correo)
        }
        view.findViewById<TextView>(R.id.txtNumCorreos).text = String.format("${customAdapter.itemCount} correos disponibles")
        val recycler = view.findViewById<RecyclerView>(R.id.recyclerCorreos)
        // Como un fragment no tiene context, tenemos que usar el método requireContext() para pedirle el contexto a la Activity que lo contiene
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = customAdapter

    }

    fun recibirDataset(dataset: MutableList<Correo>) {
        this.dataset = dataset
    }

    fun setOnItemListener(function: (Correo) -> Unit) {
        listener = object : Listener {
            override fun onCorreoSeleccionado(correo: Correo) {
                function(correo)
            }
        }
    }
}