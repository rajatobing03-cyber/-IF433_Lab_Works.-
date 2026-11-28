package oop_00000163690_RajaSalomoLumbanTobing.week12

class InsufficientMoneyException(
    val amount: Double,
    val balance: Double
) : Exception("Attempted $amount, balance: $balance")

class BankAccount(var balance: Double) {

    fun withdraw(amount: Double) {
        if (amount < 0) {
            throw IllegalArgumentException("Amount Must Be Positive")
        }

        if (amount > balance) {
            throw InsufficientMoneyException(amount, balance)
        }

        balance -= amount
        println("Withdrawal successful. Remaining: $balance")
    }
}