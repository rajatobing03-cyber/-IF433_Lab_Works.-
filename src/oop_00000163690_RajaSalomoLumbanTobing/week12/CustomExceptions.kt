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

fun main () {
    println("=== TEST MULTIPLE CATCH ===")
    val account = BankAccount(100.0)

    try{
        account.withdraw(150.0)
    } catch (e: InsufficientMoneyException) {
        println("Caught Domain Error: Uang tidak cukup. ${e.message}")
    }  catch (e: IllegalArgumentException) {
        println("Caught Argument Error: Input tidaK valid. ${e.message}")
    } catch (e: Exception) {
        println("Caught General Error: Terjadi keselahan tidak terduga ${e.message}")
    }
}