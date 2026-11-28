package lab2;

/**
 * Задание 8.2. Проверка числа на простоту.
 */
public final class PrimeChecker {

    private PrimeChecker() {
    }

    /**
     * Возвращает true, если n — простое число.
     * Числа меньше 2 (в т.ч. отрицательные) простыми не являются.
     */
    public static boolean isPrime(long n) {
        if (n < 2) {
            return false;
        }
        if (n < 4) {
            return true; // 2 и 3
        }
        if (n % 2 == 0) {
            return false;
        }
        for (long d = 3; d <= n / d; d += 2) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }
}
