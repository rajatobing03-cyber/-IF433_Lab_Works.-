package oop_00000163690_RajaSalomoLumbanTobing.week11

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()

    SmartDevice(
        "Philips WiZ Living Room",
        "Lighting",
        true,
        12
    ).apply {
    }.also {
        homeDevices.add(it)
    }

    SmartDevice("Ezviz Outdoor", "Camera")
        .apply {
            isOnline = true
            powerLoad = 5
        }
        .also {
            println("LOG) Kamera terhubung")
            homeDevices.add(it)
        }

    val acInverter = run {
        SmartDevice(
            "Daikin Inverter (Kabel 3x2.5)",
            "HVAC",
            false,
            800
        )
    }

    homeDevices.add(acInverter)

    homeDevices.add(
        SmartDevice(
            "Picolo's Auto Feeder",
            "Pet Care",
            true,
            10
        )
    )

    println("Smart Home Dashboard")
    println("Jumlah perangkat: ${homeDevices.size}")
}