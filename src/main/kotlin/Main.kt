fun calculateCommission(amount: Double): Double {
    val percentageCommission = amount * 0.0075
    return if (percentageCommission < 35) 35.0 else percentageCommission
}

fun main() {
    // Пример использования: можно заменить на ввод от пользователя
    val amount = 5000.0 // сумма перевода в рублях
    val commission = calculateCommission(amount)
    println("Сумма перевода: ${amount} руб.")
    println("Комиссия: ${commission} руб.")
}