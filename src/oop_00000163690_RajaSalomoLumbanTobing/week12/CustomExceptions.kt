package oop_00000163690_RajaSalomoLumbanTobing.week12

class InsufficientMoneyException(
    val amount: Double,
    val balance: Double,
) : Exception("Attempted $amount, balance: $balance")