package lab2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Задание 8.1. Модульные тесты простого калькулятора.
 */
@DisplayName("Калькулятор")
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ---------- Сложение ----------

    @Test
    @DisplayName("Сложение положительных чисел")
    void addPositive() {
        assertEquals(5, calculator.add(2, 3), DELTA);
    }

    @Test
    @DisplayName("Сложение с отрицательным числом")
    void addNegative() {
        assertEquals(-1, calculator.add(2, -3), DELTA);
    }

    @Test
    @DisplayName("Сложение с нулём")
    void addZero() {
        assertEquals(7, calculator.add(7, 0), DELTA);
    }

    @Test
    @DisplayName("Сложение дробных чисел")
    void addFractions() {
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
    }

    // ---------- Вычитание ----------

    @Test
    @DisplayName("Вычитание")
    void subtract() {
        assertEquals(6, calculator.subtract(10, 4), DELTA);
    }

    @Test
    @DisplayName("Вычитание с отрицательным результатом")
    void subtractNegativeResult() {
        assertEquals(-6, calculator.subtract(4, 10), DELTA);
    }

    @Test
    @DisplayName("Вычитание числа из самого себя даёт 0")
    void subtractSelf() {
        assertEquals(0, calculator.subtract(123.45, 123.45), DELTA);
    }

    // ---------- Умножение ----------

    @Test
    @DisplayName("Умножение")
    void multiply() {
        assertEquals(42, calculator.multiply(6, 7), DELTA);
    }

    @Test
    @DisplayName("Умножение на ноль")
    void multiplyByZero() {
        assertEquals(0, calculator.multiply(999, 0), DELTA);
    }

    @Test
    @DisplayName("Умножение отрицательных чисел")
    void multiplyNegatives() {
        assertEquals(15, calculator.multiply(-3, -5), DELTA);
    }

    // ---------- Деление ----------

    @Test
    @DisplayName("Деление нацело")
    void divide() {
        assertEquals(5, calculator.divide(20, 4), DELTA);
    }

    @Test
    @DisplayName("Деление с дробным результатом")
    void divideFraction() {
        assertEquals(2.5, calculator.divide(5, 2), DELTA);
    }

    @Test
    @DisplayName("Деление отрицательного числа")
    void divideNegative() {
        assertEquals(-3, calculator.divide(-9, 3), DELTA);
    }

    @Test
    @DisplayName("Деление на ноль выбрасывает ArithmeticException")
    void divideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(1, 0));
    }
}
