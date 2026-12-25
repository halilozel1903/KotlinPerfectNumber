fun main() {
    (1..10_000).filter(::isPerfectNumber).forEach { number ->
        println("$number = ${properDivisors(number).joinToString(" + ")}")
    }
}

/** The divisors of a number except itself. None of them is greater than half of the number. */
fun properDivisors(number: Int): List<Int> = (1..number / 2).filter { number % it == 0 }

/** A perfect number is equal to the sum of its proper divisors. */
fun isPerfectNumber(number: Int): Boolean =
    number > 1 && properDivisors(number).sum() == number
