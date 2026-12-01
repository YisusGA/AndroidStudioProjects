package es.dam2.actividad2fragments.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import es.dam2.actividad2fragments.R


class DetalleCorreoFragment : Fragment() {
    private lateinit var remitente: String
    private lateinit var destinatario: String
    private lateinit var cuerpo: String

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

    fun rellenarDatosCorreo(remitente: String, destinatario: String, cuerpo: String) {
        this.remitente = remitente
        this.destinatario = destinatario
        this.cuerpo = cuerpo
    }

    private fun mostrarDatos() {
        view?.findViewById<TextView>(R.id.txtRemitenteFragmentCorreo)?.text = String.format("De: $remitente")
        view?.findViewById<TextView>(R.id.txtDestinatarioFragmentCorreo)?.text = String.format("Para: $destinatario")
        view?.findViewById<TextView>(R.id.txtCuerpoFragmentCorreo)?.text = cuerpo
    }
}