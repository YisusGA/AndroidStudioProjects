package es.dam2.actividad2fragments

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Correo(
    val remitente: String,
    val destinatario: String,
    val cuerpo: String,
    val image: Int?
) : Parcelable
