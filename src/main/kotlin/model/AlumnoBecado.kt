package pe.edu.tecsup.model

class AlumnoBecado (
    codigo: String,
    nombre: String,
    private var porcentajeBeca: Double
) : Alumno(codigo, nombre) {

    override fun calcularMatricula(): Double {
        return 950.0 * (1 - porcentajeBeca)
    }
}