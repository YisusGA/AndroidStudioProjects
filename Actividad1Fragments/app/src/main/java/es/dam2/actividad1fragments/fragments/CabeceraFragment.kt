package es.dam2.actividad1fragments.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import es.dam2.actividad1fragments.R

class CabeceraFragment : Fragment() {
    private lateinit var imagen: ImageView
    private var bosque = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_cabecera, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        imagen = view.findViewById<ImageView>(R.id.imgCabecera)
        imagen.setImageResource(R.drawable.bosque)
        bosque = true
    }

    fun cambiarImagen() {
        if (bosque) {
            imagen.setImageResource(R.drawable.montana)
            bosque = false
        } else {
            imagen.setImageResource(R.drawable.bosque)
            bosque = true
        }
    }
}