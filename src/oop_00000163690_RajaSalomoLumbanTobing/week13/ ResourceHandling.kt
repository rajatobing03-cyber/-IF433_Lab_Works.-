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
}