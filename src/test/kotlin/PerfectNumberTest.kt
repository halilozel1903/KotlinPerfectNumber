import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class PerfectNumberTest {
    @Test
    fun `finds the four perfect numbers up to 10,000`() {
        assertEquals(listOf(6, 28, 496, 8128), (1..10_000).filter(::isPerfectNumber))
    }

    @Test
    fun `a number is not its own proper divisor`() {
        assertEquals(listOf(1, 2, 3, 4, 6), properDivisors(12))
        assertEquals(emptyList(), properDivisors(1))
    }

    @Test
    fun `zero, one and negative numbers are not perfect`() {
        for (number in listOf(-6, 0, 1)) assertFalse(isPerfectNumber(number), "$number")
    }
}
