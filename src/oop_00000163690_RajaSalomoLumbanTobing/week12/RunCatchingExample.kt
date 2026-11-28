package oop_00000163690_RajaSalomoLumbanTobing.week12

fun main() {
    println("=== TEST RUNCATING ===")
    val result: Result<Int> = runCatching{
        "42X".toInt()
    }

    val safeValue = result.getOrElse { -1 }
    println("safe Value (getOrElse $safeValue): $safeValue)")

    val recoverd = result.recover { 0 }.getOrNull()
    println("recoverd Value: $recoverd")

    runCatching {
        "100".toInt()
    }.onSuccess { v ->
        println("Berhasil dikonversi: $v")
    }.onFailure { e ->
        println("Gagal konversi: ${e.message}")
    }
}