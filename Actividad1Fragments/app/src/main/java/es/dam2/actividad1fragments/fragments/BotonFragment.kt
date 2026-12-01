package es.dam2.actividad1fragments.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import es.dam2.actividad1fragments.BotonListener
import es.dam2.actividad1fragments.R

class BotonFragment : Fragment() {
    var listener: BotonListener? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_boton, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val boton = view.findViewById<Button>(R.id.btnCambioActivity)
        boton.setOnClickListener {
            listener?.onBotonSeleccionado()
        }
    }

    // En este caso, se completa el método onBotonSeleccionado() de la interface con un comportamiento
    // vacío. Y ese comportamiento vacío se define al llamar a BotonFragment.setBotonListener en la MainActivity
    fun setBotonListener(function: () -> Unit) {
        listener = object: BotonListener {
            override fun onBotonSeleccionado() {
                function()
            }

        }
    }
}
