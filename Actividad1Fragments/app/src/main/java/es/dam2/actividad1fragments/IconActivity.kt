package es.dam2.actividad1fragments

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import es.dam2.actividad1fragments.fragments.CabeceraFragment
import es.dam2.actividad1fragments.fragments.IconoFragment

class IconActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_icon)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val frgIcono = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewIcono) as IconoFragment
        frgIcono?.setIconoListener {
            val frgCabecera = supportFragmentManager.findFragmentById(R.id.fragmentContainerViewCabecera) as CabeceraFragment
            frgCabecera.cambiarImagen()
        }



    }
}