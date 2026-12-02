fun main() {

    val totalMinutes = 135

    val hours = totalMinutes.toDouble() / 60
    val Name = totalMinutes % 60

    println("Полных часов: $hours")
    println("Полных минут: $Name")
}