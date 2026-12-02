fun coverToSeconds(minutes: Int): Int {
    return minutes * 60
}

fun parseMinutes(text: String): Int? {
    val num = text.trim().toIntOrNull()
    if (num != null && num in 0..120) {
        return num
    }
    return null
}

fun main() {
    println(parseMinutes("0"))

    println(parseMinutes("125"))

    println(parseMinutes("abcd"))

    println(parseMinutes(" 100 "))

    println(parseMinutes("-65"))
}
