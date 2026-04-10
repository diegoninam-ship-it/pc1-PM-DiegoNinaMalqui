package pe.edu.tecsup.model

interface Tratable {
    fun diagnosticar(): String
    fun calcularCostoConsulta(): Double
    fun mostrarFicha()
}