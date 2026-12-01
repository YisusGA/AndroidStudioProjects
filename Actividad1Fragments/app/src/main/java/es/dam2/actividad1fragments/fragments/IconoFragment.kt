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

    // Esta función básicamente recibe una función que hemos llamado function (se podría llamar de
    // cualquier forma), que tiene un comportamiento vacío. Y le pasa ese comportamiento vacío
    // al método de la interface onImagenSeleccionada Y en el método onViewCreated, se crea un listener asociado al icono,
    // que lanza la function de aquí al hacer click en el icono.
    // Y al llamar a la función IconoFragment.setIconoListener desde la
    // IconoActivity, se define el comportamiento de la function, que va a ser llamar a la function cambiarImagen() de
    // de CabeceraFragment, que la usa para cambiar la imagen de CabeceraFragment
    fun setIconoListener(function: () -> Unit) {
        listener = object: IconoListener {
            override fun onIconoSeleccionado() {
                function()
            }
        }
    }

}