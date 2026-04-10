package pe.edu.tecsup.model

class AlumnoRegular (
    codigo: String,
    nombre: String,
    private var creditosInscritos: Int
) : Alumno(codigo, nombre) {

    override fun calcularMatricula(): Double {
        return creditosInscritos * 85.0
    }
}