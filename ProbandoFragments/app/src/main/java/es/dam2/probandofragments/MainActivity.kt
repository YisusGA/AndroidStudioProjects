package es.dam2.probandofragments

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.dam2.probandofragments.fragments.CabeceraFragment
import es.dam2.probandofragments.fragments.FormularioFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val frgCabecera = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewCabecera) as CabeceraFragment
        frgCabecera?.setImagenListener { pass ->
            val frgFormulario = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewFormulario) as FormularioFragment
            frgFormulario?.rellenarPass(pass)
        }

    }
}