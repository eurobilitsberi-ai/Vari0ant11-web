fun parseDistance(text: String): Int? {
    val trimmed = text.trim()
    val number = trimmed.toIntOrNull() ?: return null
    return if (number in 1..100) number else null // проверки ввода строка - целое число от 1 до 100 или null
}
fun realImageDistance(objectDistance: Int, focalLength: Int): Double? { // функция расчета действит. изображения
    if (objectDistance <= focalLength) {           // допустим предмет ближе фокуса или в фокусе, тогда действительного изображения нет
        return null
    }
    return (focalLength.toDouble() * objectDistance) / (objectDistance - focalLength)
}
fun main() {
    val dInput = readln() // Читаем это расстояния d
    val fInput = readln() // Читаем это расстояния f

    val d = parseDistance(dInput)
    val f = parseDistance(fInput)

    if (d == null || f == null) {                                       // если ввод некорректный
        println("Введите целые расстояния от 1 до 100 см.")
    } else {
        val b = realImageDistance(d, f) //  вычисляем расстояние до изображения
        if (b != null) {
            println("Действительное изображение: $b см")             // если изображение действительное (b не null)
        } else {
            if (d == f) {             // Если b == null, проверяем, почему
                println("На экране изображения нет: лучи параллельны")
            } else {
                println("На экране изображения нет: Изображение мнимое.")
            }
        }
    }
}
// Формула: b = (f * d) / (d - f)
// objectDistance - d' focalLength - f