package es.dam2.actividadjuegos

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Juego (
    val image: Int,
    val juego: String,
    val jugadores: Int,
    val duracion: Int,
    val categoria: String,
    val descripcion: String,
    var esFavorita: Boolean
) : Parcelable