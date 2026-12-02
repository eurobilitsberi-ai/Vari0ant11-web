import kotlin.math.sqrt

fun discriminant(a: Double, b: Double, c: Double): Double {
    return b * b - 4 * a * c
}

fun main() {
    val a = 1.0
    val b = -5.0
    val c = 6.0

    if (a == 0.0) {
        println("При a = 0 уравнение не квадратное")
        return
    }

    val d = discriminant(a, b, c)
    val denominator = 2 * a
    when {
        d < 0.0 -> println("Действительных корней нет")
        d == 0.0 -> println("Один действительный корень: ${-b / denominator}")
        else -> {
            val sqrtD = sqrt(d)
            val x1 = (-b - sqrtD) / denominator
            val x2 = (-b + sqrtD) / denominator
            println("Два действительных корня: $x1 и $x2")
        }
    }
}

//
// 1.0; -4.0; 4.0; Один действительный корень: 2.0
// 1.0; 0.0; 1.0; Действительных корней нет
// 0.0;	2.0; -4.0; При a = 0 уравнение не квадратное
// 1.0; -5.0; 6.0; Два действительных корня: 2.0 и 3.0