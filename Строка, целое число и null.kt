fun covertToSeconds(minutes: Int): Int {
    return minutes * 60
}

fun timerMessage(raw: String): String {
    val minutes: Int? = raw.trim().toIntOrNull()
    if (minutes == null) {
        return "Введите целое число минут"
    }

    if (minutes !in 0..120) {
        return "Допустимо от 0 до 120 минут"
    }

    val seconds = covertToSeconds(minutes)
    return "Секунд: $seconds"
}

fun main() {
    val raw = " 15 "
    println(timerMessage(raw))
}