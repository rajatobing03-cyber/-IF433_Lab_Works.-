package oop_00000163690_RajaSalomoLumbanTobing.week13

import java.io.File

fun main() {
    println(" TEST UNSAFE RESOURCES HANDLING ")
    val unsafeFile = File ("unsafe_logs.txt")
    val writer = unsafeFile.printWriter()

    writer.println("Log 1 : Membuka Koneksi Database...")
    writer.println("Log 2 : Menulis Data Pengguna...")

    writer.close()
    println(" Proses penulisan unsafe selesai ")

    println("\n=== TEST SAFE RESOURCES HANDLING ===")
    val safeFile = File ("safe_logs.txt")

    safeFile.printWriter().use { out ->
        for (i in 1..100) {
            out.println("Safe Log entry #$i: System status OK.")
        }
    }
    println("100 baris log berhasil di-generate dengan sangat aman.")

    println("\n=== TEST BUFFERED READER ===")
    safeFile.bufferedReader().use { reader ->
        reader.lineSequence().take(5).forEach { line ->
            println("Stream Read: $line")
        }
    }
}