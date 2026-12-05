package oop_00000163690_RajaSalomoLumbanTobing.week13
import java.io.File
import java.io.FileNotFoundException

data class Student(val name: String, val age: Int, val gpa: Double)

fun Student.toCsv() : String = "${name},${age},${gpa}"

fun fromCsv (line: String): Student {
    val parts = line.split(",")
    return Student(parts[0], parts[1].toInt(), parts[2].toDouble())
}

fun saveStudents(student: List<Student>, path: String) {
    File(path).writeText(student.joinToString(separator = "\n") { it.toCsv() })
}

fun loadStudents(path: String): List<Student> {
    return try {
        File(path).readLines().map { fromCsv(it) }
    } catch (e: FileNotFoundException) {
        println("Error: File tidak ditemukan!")
        emptyList()
    }
}

fun main() {
    val student = listOf(
        Student("Alice", age = 20, gpa = 3.8),
        Student("Bob", age = 22, gpa = 3.5),
    )
    saveStudents(student, path = "students.csv")

    val loaded = loadStudents(path = "students.csv")
    println("=== LOADED STUDENT DATA ===")
    loaded.forEach { println(it) }
}