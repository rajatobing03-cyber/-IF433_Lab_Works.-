package oop_00000163690_RajaSalomoLumbanTobing.week13

data class Student(val name: String, val age: Int, val gpa: Double)

fun Student.toCsv() : String = "${name},${age},${gpa}"

fun fromCsv (line: String): Student {
    val parts = line.split(",")
    return Student(parts[0], parts[1].toInt(), parts[2].toDouble())
}