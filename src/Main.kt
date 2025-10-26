fun main() {
    println("Введите натуральное число для перевода в двоичную систему:")
    val input = readLine()
    val number = input?.toIntOrNull()
    if (number == null || number < 0) {
        println("Введите корректное натуральное число!")
        return
    }
    if (number == 0) {
        println("Двоичное представление: 0")
        return
    }
    var n = number
    val binary = StringBuilder()
    while (n > 0) {
        binary.append(n % 2)
        n /= 2
    }
    println("Двоичное представление: ${binary.reverse()}")
}