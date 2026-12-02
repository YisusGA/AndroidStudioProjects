package es.dam2.actividad2fragments

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.dam2.actividad2fragments.databinding.ActivityMainBinding
import es.dam2.actividad2fragments.fragments.DetalleCorreoFragment
import es.dam2.actividad2fragments.fragments.ListaCorreosFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var dataset: MutableList<Correo>
    // Esto no lo pide el enunciado. Para almacenar el correo seleccionado, en caso de que se esté en
    // modo portrait en la Activity de DetalleCorreo, se ponga el móvil en modo landscape y luego se
    // dé al botón Volver desde ahí. Al almacenarlo y recuperarlo, en la vista de landscape se seguirán
    // mostrando los datos del correo que se estaba viendo en la Activity de DetalleCorreo, en el fragment
    // DetalleCorreoFragment de la MainActivity. Para que esto funcione, va en consonancia con el método
    // fun onSaveInstanceState(outState: Bundle) y con el bloque de código marcado como
    // "Se recupera el correo seleccionado y se mandan sus datos al fragment de correo" dentro del
    // método onCreate()
    private var correoSeleccionado: Correo? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dataset = mutableListOf(
            Correo("Jimmy", "Johan", "Vamos a echarnos un Isaac", null),
            Correo("Yisus", "C.C.", "Relaja la raja, que tu asignatura es optativa", null),
            Correo("Yasmin", "Raquel", "¿Mañana podemos hacer un ejercicio tipo examen?", null),
            Correo("Alberto", "@all", "Las navidades han hecho magia, chavales", R.drawable.meme_gato_mago)
        )

        val frgListaCorreo =
            supportFragmentManager.findFragmentById(R.id.fragmentContainerViewCorreos) as ListaCorreosFragment
        frgListaCorreo.recibirDataset(dataset)
        frgListaCorreo.setOnItemListener { correo ->
            correoSeleccionado = correo
            when (resources.configuration.orientation) {
                Configuration.ORIENTATION_PORTRAIT -> {
                    val intent = Intent(this@MainActivity, DetalleCorreo::class.java)
                    intent.putExtra("CorreoSeleccionado", correo)
                    startActivity(intent)
                }
                Configuration.ORIENTATION_LANDSCAPE -> {
                    val frgDetalleCorreo = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewDetalleCorreo) as DetalleCorreoFragment
                    frgDetalleCorreo.rellenarDatosCorreo(correo.remitente, correo.destinatario, correo.cuerpo, correo.image)
                }
                else -> {
                    TODO()
                }
            }

        }

        // Se recupera el correo seleccionado y se mandan sus datos al fragment de correo
        correoSeleccionado = savedInstanceState?.getParcelable("correoSeleccionado", Correo::class.java)
        if (correoSeleccionado !=  null && resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            val frgDetalleCorreo = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewDetalleCorreo) as DetalleCorreoFragment
            frgDetalleCorreo.rellenarDatosCorreo(correoSeleccionado!!.remitente, correoSeleccionado!!.destinatario, correoSeleccionado!!.cuerpo, correoSeleccionado!!.image)
        }
    }

    // Para guardar el correo seleccionado al cambiar de Activity. Luego se recupera en el onCreate()
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putParcelable("correoSeleccionado", correoSeleccionado)
    }

}
