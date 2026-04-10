package pe.edu.tecsup.model

class Perro(
    nombre: String,
    edad: Int,
    peso: Double,
    var raza: String
) : Mascota(nombre, edad, peso), Tratable {

    override fun emitirSonido(): String = "Guau"

    override fun diagnosticar(): String {
        return "El perro está en buen estado general."
    }

    override fun calcularCostoConsulta(): Double {
        return 80.0 + (peso * 2.5)
    }

    override fun mostrarFicha() {
        mostrarDatos()
        println("Raza: $raza")
        println("Sonido: ${emitirSonido()}")
        println("Diagnóstico: ${diagnosticar()}")
        println("Costo Consulta: ${calcularCostoConsulta()}")
        println("---------------------------")
    }
}