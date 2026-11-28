package lab2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Задание 8.2. Параметризованные тесты проверки числа на простоту.
 */
@DisplayName("Проверка на простоту")
class PrimeCheckerTest {

    @ParameterizedTest(name = "{0} — простое")
    @ValueSource(longs = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 97, 101, 7919, 2147483647L})
    void primes(long n) {
        assertTrue(PrimeChecker.isPrime(n));
    }

    @ParameterizedTest(name = "{0} — не простое")
    @ValueSource(longs = {4, 6, 8, 9, 15, 21, 25, 49, 100, 121, 7917, 1000000})
    void composites(long n) {
        assertFalse(PrimeChecker.isPrime(n));
    }

    @ParameterizedTest(name = "{0} — не простое (меньше 2)")
    @ValueSource(longs = {1, 0, -1, -7, -13})
    void lessThanTwo(long n) {
        assertFalse(PrimeChecker.isPrime(n));
    }

    @ParameterizedTest(name = "isPrime({0}) = {1}")
    @CsvSource({
            "1, false",
            "2, true",
            "3, true",
            "4, false",
            "17, true",
            "18, false",
            "1000003, true",
            "1000001, false"
    })
    void table(long n, boolean expected) {
        assertEquals(expected, PrimeChecker.isPrime(n));
    }
}
