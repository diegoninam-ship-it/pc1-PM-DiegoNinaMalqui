package pe.edu.tecsup

import pe.edu.tecsup.model.*

fun main() {

    val c1 = Curso("C101", "Matemática")
    val c2 = Curso("C102", "Programación")
    val c3 = Curso("C103", "Base de Datos")

    val a1 = AlumnoRegular("A001", "Carlos", 5)
    val a2 = AlumnoRegular("A002", "Lucía", 6)
    val a3 = AlumnoBecado("A003", "Pedro", 0.25)
    val a4 = AlumnoBecado("A004", "Ana", 0.50)

    val alumnos: List<Alumno> = listOf(a1, a2, a3, a4)

    for (a in alumnos) {
        a.inscribirCurso(c1)
        a.inscribirCurso(c2)
        a.inscribirCurso(c3)
    }

    for (a in alumnos) {
        a.mostrarResumen()
    }
}