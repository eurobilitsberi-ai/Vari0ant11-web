data class Stop(val name: String, val minutes: Int)

fun totalMinutes(stops: List<Stop>): Int {
    var total = 0
    for (stop in stops) {
        total += stop.minutes
    }
    return total
}

fun main() {
    val initial: List<Stop> = listOf(
        Stop("Вход", 5),
        Stop("Смотровая площадка", 15)
    )
    val route: MutableList<Stop> = initial.toMutableList()

    route.add(Stop("Выход", 4))
    route[0] = route[0].copy(minutes = 9)
    val removed = route.removeAt(1)

    for (stop in route) {
        println("${stop.name}: ${stop.minutes} мин")
    }
    println("Удалена остановка: ${removed.name}")
    println("Исходное время: ${totalMinutes(initial)} мин")
    println("Новое время: ${totalMinutes(route)} мин")

    println(route.getOrNull(1))
}