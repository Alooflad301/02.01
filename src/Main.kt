//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Введите строку:")
    val input = readLine() ?: ""
    if (input.isEmpty()) {
        println("Пустая строка")
        return
    }
    val result = StringBuilder()
    var count = 1

    for (i in 1 until input.length) {
        if (input[i] == input[i - 1]) {
            count++
        } else {
            result.append(input[i - 1])
            if (count > 1) {
                result.append(count)
            }
            count = 1
        }
    }
    result.append(input[input.length - 1])
    if (count > 1) {
        result.append(count)
    }
    println("Результат: $result")
}