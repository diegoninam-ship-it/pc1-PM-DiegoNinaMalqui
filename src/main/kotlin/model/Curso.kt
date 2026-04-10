package pe.edu.tecsup.model

class Curso (
    var codigo: String,
    var nombre: String
) {
    fun mostrarInfo() {
        println("$codigo - $nombre")
    }
}