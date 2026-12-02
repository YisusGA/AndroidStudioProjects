package es.dam2.actividad2fragments

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.dam2.actividad2fragments.databinding.ActivityDetalleCorreoBinding
import es.dam2.actividad2fragments.fragments.DetalleCorreoFragment

class DetalleCorreo : AppCompatActivity() {
    private lateinit var binding: ActivityDetalleCorreoBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetalleCorreoBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        setContentView(R.layout.activity_detalle_correo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val correo = intent.getParcelableExtra("CorreoSeleccionado", Correo::class.java)
        if (correo != null) {
            val frgDetalleCorreo = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewDetalleCorreo) as DetalleCorreoFragment
            frgDetalleCorreo.rellenarDatosCorreo(correo.remitente, correo.destinatario, correo.cuerpo, correo.image)
        }

        binding.btnVolver.setOnClickListener {
            this.finish()
        }
    }
}