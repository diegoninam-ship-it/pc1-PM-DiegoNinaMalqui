package pe.edu.tecsup.model

abstract class Alumno (
    protected var codigo: String,
    protected var nombre: String
) {

    protected val cursos = mutableListOf<Curso>()

    abstract fun calcularMatricula(): Double

    fun inscribirCurso(c: Curso) {
        if (cursos.size >= 6) {
            println(" $nombre ya alcanzó el máximo de cursos (6)")
        } else {
            cursos.add(c)
        }
    }

    fun mostrarResumen() {
        println("Código: $codigo")
        println("Nombre: $nombre")
        println("Cursos inscritos:")

        for (c in cursos) {
            c.mostrarInfo()
        }

        println("Total matrícula: ${calcularMatricula()}")
        println("---------------------------")
    }
}