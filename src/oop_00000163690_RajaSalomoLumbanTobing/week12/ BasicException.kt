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