package pe.edu.tecsup

import pe.edu.tecsup.model.*
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val dueno1 = Dueno("Carlos", "999111222")
    val dueno2 = Dueno("Ana", "988777666")

    val perro1 = Perro("Firulais", 3, 10.0, "Labrador")
    val gato1 = Gato("Michi", 2, 4.5, true)
    val perro2 = Perro("Rex", 5, 12.0, "Pastor Alemán")

    dueno1.registrarMascota(perro1)
    dueno1.registrarMascota(gato1)

    dueno2.registrarMascota(perro2)

    dueno1.listarMascotas()
    dueno2.listarMascotas()
}