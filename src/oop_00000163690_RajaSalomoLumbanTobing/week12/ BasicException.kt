package oop_00000163690_RajaSalomoLumbanTobing.week12

fun divide(a: Int, b: Int): Int {
    try {
        return a / b
    } catch (e: ArithmeticException) {
        println("Error: ${e.message}")
        return -1
    } finally {
        print("Division attempt finished")
    }
}
fun main() {
    println("=== TEST TRY EXPRESSION ===")
    val inputString = "123A"

    val result: Int = try {
        Integer.parseInt(inputString)
    } catch (e: ArithmeticException) {
        -1
    }
    println("Hasil Parsing: $result")
}