package oop_00000163690_RajaSalomoLumbanTobing.week12

sealed class FeederException(msg: String) : Exception(msg)

class OutOfFoodException :
    FeederException("Stok makanan habis")

class MotorJammedException :
    FeederException("Motor dispenser tersangkut (jammed)")