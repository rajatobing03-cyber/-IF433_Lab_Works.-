package oop_00000163690_RajaSalomoLumbanTobing.week11

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()

    // No 4
    SmartDevice(
        "Philips WiZ Living Room",
        "Lighting",
        true,
        12
    ).apply {

    }.also {
        homeDevices.add(it)
    }

    // No 5
    SmartDevice("Ezviz Outdoor", "Camera")
        .apply {
            isOnline = true
            powerLoad = 5
        }
        .also {
            println("LOG) Kamera terhubung")
            homeDevices.add(it)
        }

    // No 6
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

    // No 7
    val searchResult = homeDevices.find {
        it.category == "Camera"
    }

    searchResult?.let {
        println(it.diagnose())
    }
    with(homeDevices) {
        println("=== Ringkasan Perangkat ===")
        println("Jumlah perangkat: ${this.size}")
    }

    val totalPower = homeDevices.run {
        sumOf { it.powerLoad }
    }

    println("Total daya: $totalPower Watt")
    println("Smart Home Dashboard")
    println("Jumlah perangkat: ${homeDevices.size}")

    homeDevices.forEach {
        println(it.diagnose())
    }
}