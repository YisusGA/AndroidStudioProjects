package es.dam2.actividad2fragments.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import es.dam2.actividad2fragments.R


class DetalleCorreoFragment : Fragment() {
    private var remitente = ""
    private var destinatario = ""
    private var cuerpo = ""
    private var imagen: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_detalle_correo, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mostrarDatos()
    }

    // Cuando probé a que esta función, que es llamada por la Activity DetalleCorreo, cambiará
    // directamente el texto de los 3 View con los 3 String que recibe, no funcionaba, porque resulta
    // que la View aun no estaba Created. Por lo tanto, ahora desde DetalleCorreo se llama a esta función,
    // que lo que hace es inicializar el valor de las variables. Y en el método onViewCreated de este
    // fragment, que me asegura que la View ya existe, es desde donde lanzo la función mostrarDatos()

    fun rellenarDatosCorreo(remitente: String, destinatario: String, cuerpo: String, imagen: Int?) {
        this.remitente = remitente
        this.destinatario = destinatario
        this.cuerpo = cuerpo
        this.imagen = null
        if (imagen != null) {
           this.imagen = imagen
        }
        // Muestra los datos si la vista ya existe, lo que ocurre en orientación landscape, al
        // seleccionar un correo y mandar los datos del correo al fragment de detalles qua ya existe
        // en la vista. Si no existe, esta llamada a mostrarDatos() de aquí no hará nada, y la llamada
        // que mostrará los datos será la que hay en onViewCreated()
        mostrarDatos()
    }

    private fun mostrarDatos() {
        view?.findViewById<TextView>(R.id.txtRemitenteFragmentCorreo)?.text = String.format("De: $remitente")
        view?.findViewById<TextView>(R.id.txtDestinatarioFragmentCorreo)?.text = String.format("Para: $destinatario")
        view?.findViewById<TextView>(R.id.txtCuerpoFragmentCorreo)?.text = cuerpo
        val imageView = view?.findViewById<ImageView>(R.id.imgCuerpoFragmentCorreo)
        if (imagen != null) {
            imageView?.setImageResource(imagen!!)
            imageView?.visibility = View.VISIBLE
        } else {
            imageView?.visibility = View.GONE
        }
    }
}