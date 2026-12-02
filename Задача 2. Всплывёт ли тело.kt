fun parseMeasurement(text: String): Int? {
    val trimmed = text.trim()
    val number = trimmed.toIntOrNull() ?: return null
    return if (number in 1..10000) number else null
}

fun density(massG: Int, volumeCm3: Int): Double { // Функция вычисления плотности
    return massG.toDouble() / volumeCm3     //  переводим массу в Double перед делением чтобы не потерять дроби
}
// функция определения состояния тела
fun floatState(bodyDensity: Double): String {
    val waterDensity = 1.0
    return when {
        bodyDensity > waterDensity -> "Утонет"
        bodyDensity < waterDensity -> "Всплывёт"
        else -> "Останется на той же глубине"
    }
}
fun main() {
    val massInput = readln()   //масса
    val volumeInput = readln() // и объём
    val mass = parseMeasurement(massInput)
    val volume = parseMeasurement(volumeInput)

    if (mass == null || volume == null) {                           // если какое-то значение одно не прошло то сразу (равно null)

        println("Масса и объём должны быть целыми числами от 1 до 10000.")
    } else {
        val bodyDensity = density(mass, volume) // если так то считаем плотность и выводим результат
        println(floatState(bodyDensity))
    }
}