package com.example.myfirstapp

class Song(
    val title: String,
    val artist: String,
    val yearPublished: Int,
    val playCount: Int
) {
    // Propiedad calculada (no necesita almacenarse, se calcula cada vez)
    val isPopular: Boolean
        get() = playCount >= 1000

    // Método para imprimir la descripción
    fun printDescription() {
        println("$title, interpretada por $artist, se lanzó en $yearPublished.")
    }
}
fun main() {
    val song1 = Song("Bohemian Rhapsody", "Queen", 1975, 1500)
    val song2 = Song("Despacito", "Luis Fonsi", 2017, 500)

    song1.printDescription()
    println("¿Es popular? ${song1.isPopular}")

    song2.printDescription()
    println("¿Es popular? ${song2.isPopular}")
}