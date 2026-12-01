package es.dam2.probandofragments.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import es.dam2.probandofragments.ImagenListener
import es.dam2.probandofragments.R

class CabeceraFragment : Fragment() {
    var listener: ImagenListener? = null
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

    // Importante sobreescribir el método onViewCreated, pues al crear el fragment, no lo pone
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val imagen = view.findViewById<ImageView>(R.id.imgCabecera)
        imagen.setOnClickListener {
            listener?.onImagenSeleccionada("passSecreta")
        }
    }

    // Esta función básicamente recibe una función que hemos llamado seleccion (se podría llamar de
    // cualquier forma), que es un consumer de un String. Y le pasa ese comportamiento de consumer
    // al método de la interface onImagenSeleccionada Y en el método onViewCreated, se crea un listener asociado a la imagen,
    // que lanza la function de aquí al hacer click en el icono. Y al llamar a la función CabeceraFragment.setImagenListener desde la
    // MainActivity, se consume esta String para pasársela a la función rellenarPass(pass: String)
    // de FormularioFragment, que la usa para cambiar el texto de su campo de contraseña
    fun setImagenListener(seleccion: (String) -> Unit) {
        listener = object: ImagenListener {
            override fun onImagenSeleccionada(pass:String) {
                seleccion(pass)
            }
        }
    }

}