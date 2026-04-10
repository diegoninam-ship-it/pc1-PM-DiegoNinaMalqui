package pe.edu.tecsup.model

class Gato(
    nombre: String,
    edad: Int,
    peso: Double,
    var esIndoor: Boolean
) : Mascota(nombre, edad, peso), Tratable {

    override fun emitirSonido(): String = "Miau"

    override fun diagnosticar(): String {
        return if (esIndoor)
            "Gato indoor en buen estado."
        else
            "Gato expuesto, revisar vacunas."
    }

    override fun calcularCostoConsulta(): Double {
        return 65.0 + (peso * 2.0)
    }

    override fun mostrarFicha() {
        mostrarDatos()
        println("Es indoor: $esIndoor")
        println("Sonido: ${emitirSonido()}")
        println("Diagnóstico: ${diagnosticar()}")
        println("Costo Consulta: ${calcularCostoConsulta()}")
        println("---------------------------")
    }
}