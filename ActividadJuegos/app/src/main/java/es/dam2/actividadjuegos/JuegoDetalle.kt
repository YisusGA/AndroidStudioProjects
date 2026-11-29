package es.dam2.actividadjuegos

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.dam2.actividadjuegos.databinding.ActivityJuegoDetalleBinding

class JuegoDetalle : AppCompatActivity() {
    private lateinit var binding: ActivityJuegoDetalleBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityJuegoDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val juego = intent.getParcelableExtra<Juego>("JuegoSeleccionado", Juego::class.java)

        if (juego != null) {

            binding.imgDetalleJuego.setImageResource(juego.image)
            binding.txtDetalleJuego.text = juego.juego
            binding.txtDetalleJugadores.text = String.format("${juego.jugadores} jugadores")
            binding.txtDetalleDuracion.text = String.format("${juego.duracion} minutos")
            binding.txtDetalleCategoria.text = juego.categoria
            binding.txtDetalleDescripcion.text = juego.descripcion
            binding.imgDetalleFavorito.setImageResource(if (juego.esFavorita) R.drawable.ic_favorito_on else R.drawable.ic_favorito_off)

            binding.imgDetalleFavorito.setOnClickListener {
                juego.esFavorita = !juego.esFavorita
                binding.imgDetalleFavorito.setImageResource(if (juego.esFavorita) R.drawable.ic_favorito_on else R.drawable.ic_favorito_off)
            }
        }

        binding.btnVolver.setOnClickListener {
            this.finish()
        }

    }
}