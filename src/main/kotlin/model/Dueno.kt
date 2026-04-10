package pe.edu.tecsup.model

class Dueno(
    var nombre: String,
    var telefono: String
) {

    private val mascotas = mutableListOf<Mascota>()

    fun registrarMascota(m: Mascota) {
        mascotas.add(m)
    }

    fun listarMascotas() {
        println("Dueño: $nombre")
        println("Teléfono: $telefono")
        println("Mascotas:")

        for (m in mascotas) {
            if (m is Tratable) {
                m.mostrarFicha()
            }
        }
    }
}