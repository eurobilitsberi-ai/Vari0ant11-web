fun parseDelay(text: String): Int? {
    val trimmed = text.trim()
    val number = trimmed.toIntOrNull() ?: return null // Пытаемся превратить в число. если не выходит возвращаем null
    return if (number in 1..500) number else null // Если число в диапазоне от 1 до500, возвращаем его, а если нет то null
}
fun distanceCm(delayMs: Int): Int { // расчёт расстояния
                                                // 340 м/с умножаем на 100 = 34000 см/с. 1 м/с звук проходит 34 сантиметров
                                                // Путь туда и обратно, делим на 2.
    val multiplier = 17             //          Множитель = 17
    return delayMs * multiplier
}
fun main() {
    val input = readln()                                        // это когда я допустим пользователь ввожу с клавиатуры чтобы читала
    val delay = parseDelay(input)                               // Проверяем ввод функцией
    if (delay == null) {
        println("Введите целое число миллисекунд от 1 до 500.")     // функция вернула null (ошибка) и тогда выводим что неправильно
    } else {
        val distance = distanceCm(delay)                //    ввод корректный считаем и выводим расстояние в терминал
        println("Расстояние: $distance см")
    }
}