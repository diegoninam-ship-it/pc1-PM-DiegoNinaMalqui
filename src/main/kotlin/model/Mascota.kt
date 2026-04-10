package pe.edu.tecsup.model

abstract class Mascota(
    protected var nombre: String,
    protected var edad: Int,
    protected var peso: Double
) {

    abstract fun emitirSonido(): String

    fun mostrarDatos() {
        println("Nombre: $nombre | Edad: $edad | Peso: $peso kg")
    }
}