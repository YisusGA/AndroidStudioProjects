package es.dam2.actividad2fragments

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.dam2.actividad2fragments.databinding.ActivityMainBinding
import es.dam2.actividad2fragments.fragments.ListaCorreosFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var dataset: MutableList<Correo>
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
            Correo("Jimmy", "Johan", "Vamos a echarnos un Isaac"),
            Correo("Yisus", "C.C.", "Relaja la raja, que tu asignatura es optativa"),
            Correo("Yasmin", "Raquel", "¿Mañana podemos hacer un ejercicio tipo examen?")
        )

        val frgListaCorreo =
            supportFragmentManager.findFragmentById(R.id.fragmentContainerViewCorreos) as ListaCorreosFragment
        frgListaCorreo.recibirDataset(dataset)
        frgListaCorreo.setOnItemListener { correo ->
            val intent = Intent(this@MainActivity, DetalleCorreo::class.java)
            intent.putExtra("CorreoSeleccionado", correo)
            startActivity(intent)
        }
    }
}
