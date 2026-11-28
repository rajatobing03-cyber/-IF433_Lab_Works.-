package oop_00000163690_RajaSalomoLumbanTobing.week11

fun main() {

    val homeDevices = mutableListOf<SmartDevice>()

    SmartDevice(
        name = "Philips WiZ Living Room",
        category = "Lighting",
        isOnline = true,
        powerLoad = 12
    ).apply {

    }.also {
        homeDevices.add(it)
    }

    println("Smart Home Dashboard")
    println("Jumlah perangkat: ${homeDevices.size}")
}