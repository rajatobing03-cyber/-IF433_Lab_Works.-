package oop_00000163690_RajaSalomoLumbanTobing.week13
import java.io.File

fun main() {
    println("=== TEST WRITE TEXT ===")
    val file = File("notes.txt")
    file.writeText("Line 1: Inisialisasi sistem.\n ")
    println("file berhasil di buat dan tulis")

    file.appendText("line 2 : Menabahkan konfigurasi baru.\n")
    println("Teks berhasil di-append.")

    println("\n=== TEST READ TEXT ===")
    val fullContent = file.readText()
    println("Membaca sekaligus:\n$fullContent")

    println("=== TEST READ LINES ===")
    val lines = file.readLines()
    lines.forEachIndexed { index, line ->
        print("Isi Index $index: $line")
    }
}

