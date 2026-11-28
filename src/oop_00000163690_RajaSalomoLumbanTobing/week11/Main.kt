package oop_00000163690_RajaSalomoLumbanTobing.week11

fun main() {
    println("=== TEST EXTENTION FUNCTION ===")
    println("Alex".addGreeting())
    println("Hi".repeatTimes(3))

    val text: String? = null
    println("Apakah null/empty? " +
            "${text.isNullorEmptyCustom()}")

    println("\n=== TEST RUN FUNCTION ===")
    val result = "kotlin".run {
        println("Memproses kata: ${this}")
        length * 2
    }
    print("Hasil kalkulasi run: $result")
}
