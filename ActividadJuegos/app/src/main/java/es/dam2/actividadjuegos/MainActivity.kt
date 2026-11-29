package es.dam2.actividadjuegos

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import es.dam2.actividadjuegos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var customAdapter: CustomAdapter
    private lateinit var dataset: MutableList<Juego>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dataset = mutableListOf(
            Juego(
                R.drawable.ajedrez, "Ajedrez", 2, 30, "Estrategia", "Descripción ajedrez",false),
            Juego(
                R.drawable.dados, "Dados viajeros", 4, 15, "Viajes dadéricos", "Descripción dados",false),
            Juego(
                R.drawable.cartas, "Parejas de colores", 4, 20, "Juego para lelos", "Descripción cartas",false),
            Juego(
                R.drawable.domino, "Dominó", 4, 25, "Viejos", "Descripción dominó",false),
        )
        customAdapter = CustomAdapter(dataset, { juego ->
            val intent = Intent(this, JuegoDetalle::class.java)
            intent.putExtra("JuegoSeleccionado", juego)
            startActivity(intent)
        })
        binding.txtNumJuegos.text = String.format("${customAdapter.itemCount} items disponibles")

        binding.recyclerViewJuegos.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerViewJuegos.adapter = customAdapter

    }
}