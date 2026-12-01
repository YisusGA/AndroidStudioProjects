package es.dam2.actividad1fragments.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import es.dam2.actividad1fragments.IconoListener
import es.dam2.actividad1fragments.R

class IconoFragment : Fragment() {
    var listener: IconoListener? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_icono, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val icono = view.findViewById<ImageView>(R.id.iconoAndroid)
        icono.setOnClickListener {
            listener?.onIconoSeleccionado()
        }
    }

    fun setIconoListener(function: () -> Unit) {
        listener = object: IconoListener {
            override fun onIconoSeleccionado() {
                function()
            }
        }
    }

}