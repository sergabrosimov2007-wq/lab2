package lab2;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Задание 8.3. Параметризованные тесты для функций из заданий 1–7.
 */
@DisplayName("Функции заданий 1–7")
class TasksTest {

    private static final double DELTA = 1e-9;

    // ===================== Задание 1. pow =====================

    @ParameterizedTest(name = "pow({0}, {1}) = {2}")
    @CsvSource({
            "2, 1, 2",          // минимальное натуральное n
            "2, 10, 1024",
            "3, 3, 27",
            "-2, 3, -8",        // отрицательное основание, нечётная степень
            "-2, 4, 16",        // отрицательное основание, чётная степень
            "0, 5, 0",          // ноль в степени
            "1, 1000, 1",       // большая степень единицы
            "0.5, 2, 0.25",     // дробное основание
            "-1, 999, -1",
            "10, 6, 1000000"
    })
    void pow(double x, int n, double expected) {
        assertEquals(expected, Tasks.pow(x, n), DELTA);
    }

    @ParameterizedTest(name = "pow(x, {0}) совпадает с Math.pow для разных x")
    @ValueSource(ints = {1, 2, 3, 5, 8, 13, 20})
    void powMatchesMathPow(int n) {
        double[] bases = {-3.5, -1, 0, 1, 1.5, 2, 7};
        for (double x : bases) {
            assertEquals(Math.pow(x, n), Tasks.pow(x, n), 1e-6, "x=" + x);
        }
    }

    @ParameterizedTest(name = "pow(2, {0}) — исключение (n не натуральное)")
    @ValueSource(ints = {0, -1, -100, Integer.MIN_VALUE})
    void powInvalidN(int n) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.pow(2, n));
    }

    // ===================== Задание 2. gcd =====================

    @ParameterizedTest(name = "gcd({0}, {1}) = {2}")
    @CsvSource({
            "48, 18, 6",
            "18, 48, 6",        // порядок аргументов не важен
            "17, 5, 1",         // взаимно простые
            "1071, 462, 21",
            "12, 12, 12",       // равные числа
            "0, 7, 7",          // один из аргументов — ноль
            "7, 0, 7",
            "0, 0, 0",          // оба нуля
            "1, 1000000, 1",
            "1000000, 250000, 250000",
            "9223372036854775807, 1, 1",              // максимальное long
            "1099511627776, 68719476736, 68719476736" // 2^40 и 2^36
    })
    void gcd(long a, long b, long expected) {
        assertEquals(expected, Tasks.gcd(a, b));
    }

    @ParameterizedTest(name = "gcd({0}, {1}) — исключение (отрицательное число)")
    @CsvSource({"-1, 5", "5, -1", "-3, -3"})
    void gcdNegative(long a, long b) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.gcd(a, b));
    }

    // ===================== Задание 3. minDigit =====================

    @ParameterizedTest(name = "minDigit({0}) = {1}")
    @CsvSource({
            "0, 0",             // ноль
            "7, 7",             // одна цифра
            "5839, 3",
            "907, 0",           // ноль в середине
            "1000, 0",          // нули в конце
            "111, 1",           // все цифры одинаковые
            "98765, 5",         // минимальная — последняя
            "123456789, 1",     // минимальная — первая
            "999999999, 9",
            "9223372036854775807, 0" // максимальное long
    })
    void minDigit(long x, int expected) {
        assertEquals(expected, Tasks.minDigit(x));
    }

    @ParameterizedTest(name = "minDigit({0}) — исключение")
    @ValueSource(longs = {-1, -5, -123})
    void minDigitNegative(long x) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.minDigit(x));
    }

    // ===================== Задание 4. fibb =====================

    @ParameterizedTest(name = "fibb({0}) = {1}")
    @CsvSource({
            "0, 0",
            "1, 1",
            "2, 1",
            "3, 2",
            "10, 55",
            "20, 6765",
            "50, 12586269025",
            "92, 7540113804746346429",    // последнее, что помещается в long
            "93, 12200160415121876738",   // уже не помещается в long
            "100, 354224848179261915075",
            "1000, 43466557686937456435688527675040625802564660517371780402481729089536555417949051890403879840079255169295922593080322634775209689623239873322471161642996440906533187938298969649928516003704476137795166849228875"
    })
    void fibb(int n, String expected) {
        assertEquals(new BigInteger(expected), Tasks.fibb(n));
    }

    @ParameterizedTest(name = "fibb({0}) = fibb({0}-1) + fibb({0}-2)")
    @ValueSource(ints = {2, 5, 37, 500, 999, 1000})
    void fibbRecurrence(int n) {
        assertEquals(Tasks.fibb(n - 1).add(Tasks.fibb(n - 2)), Tasks.fibb(n));
    }

    @ParameterizedTest(name = "fibb({0}) — исключение (вне диапазона 0..1000)")
    @ValueSource(ints = {-1, -100, 1001, 5000})
    void fibbOutOfRange(int n) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.fibb(n));
    }

    // ===================== Задание 5. pluralizeRecords =====================

    @ParameterizedTest(name = "n = {0}")
    @CsvSource({
            "0, В результате выполнения запроса было найдено 0 записей",
            "1, В результате выполнения запроса была найдена 1 запись",
            "2, В результате выполнения запроса были найдены 2 записи",
            "3, В результате выполнения запроса были найдены 3 записи",
            "4, В результате выполнения запроса были найдены 4 записи",
            "5, В результате выполнения запроса было найдено 5 записей",
            "10, В результате выполнения запроса было найдено 10 записей",
            "11, В результате выполнения запроса было найдено 11 записей",
            "12, В результате выполнения запроса было найдено 12 записей",
            "14, В результате выполнения запроса было найдено 14 записей",
            "15, В результате выполнения запроса было найдено 15 записей",
            "20, В результате выполнения запроса было найдено 20 записей",
            "21, В результате выполнения запроса была найдена 21 запись",
            "22, В результате выполнения запроса были найдены 22 записи",
            "25, В результате выполнения запроса было найдено 25 записей",
            "100, В результате выполнения запроса было найдено 100 записей",
            "101, В результате выполнения запроса была найдена 101 запись",
            "111, В результате выполнения запроса было найдено 111 записей",
            "112, В результате выполнения запроса было найдено 112 записей",
            "122, В результате выполнения запроса были найдены 122 записи",
            "1000, В результате выполнения запроса было найдено 1000 записей",
            "1001, В результате выполнения запроса была найдена 1001 запись",
            "1011, В результате выполнения запроса было найдено 1011 записей"
    })
    void pluralizeRecords(long n, String expected) {
        assertEquals(expected, Tasks.pluralizeRecords(n));
    }

    @Test
    @DisplayName("pluralizeRecords(-1) — исключение")
    void pluralizeNegative() {
        assertThrows(IllegalArgumentException.class, () -> Tasks.pluralizeRecords(-1));
    }

    // ===================== Задание 6. getSortedArray =====================

    private static Map<String, Object> obj(String name, Object value) {
        Map<String, Object> m = new HashMap<>();
        m.put("name", name);
        m.put("value", value);
        return m;
    }

    @SafeVarargs
    private static Map<String, Object>[] arr(Map<String, Object>... items) {
        return items;
    }

    private static Object[] values(Map<String, Object>[] array, String key) {
        Object[] res = new Object[array.length];
        for (int i = 0; i < array.length; i++) {
            res[i] = array[i].get(key);
        }
        return res;
    }

    static Stream<Arguments> sortCases() {
        return Stream.of(
                Arguments.of("числа",
                        arr(obj("a", 5), obj("b", 1), obj("c", 3)),
                        new Object[] {1, 3, 5}),
                Arguments.of("отрицательные и дробные числа",
                        arr(obj("a", 2.5), obj("b", -1), obj("c", 0), obj("d", -7.25)),
                        new Object[] {-7.25, -1, 0, 2.5}),
                Arguments.of("строки",
                        arr(obj("a", "груша"), obj("b", "апельсин"), obj("c", "вишня")),
                        new Object[] {"апельсин", "вишня", "груша"}),
                Arguments.of("строки с общим префиксом",
                        arr(obj("a", "abc"), obj("b", "ab"), obj("c", "abcd"), obj("d", "a")),
                        new Object[] {"a", "ab", "abc", "abcd"}),
                Arguments.of("уже отсортированный массив",
                        arr(obj("a", 1), obj("b", 2), obj("c", 3)),
                        new Object[] {1, 2, 3}),
                Arguments.of("массив в обратном порядке",
                        arr(obj("a", 4), obj("b", 3), obj("c", 2), obj("d", 1)),
                        new Object[] {1, 2, 3, 4}),
                Arguments.of("повторяющиеся значения",
                        arr(obj("a", 2), obj("b", 1), obj("c", 2), obj("d", 1)),
                        new Object[] {1, 1, 2, 2}),
                Arguments.of("один элемент",
                        arr(obj("a", 42)),
                        new Object[] {42}),
                Arguments.of("пустой массив",
                        arr(),
                        new Object[] {}),
                Arguments.of("числа и строки вперемешку (числа раньше строк)",
                        arr(obj("a", "b"), obj("b", 10), obj("c", "a"), obj("d", 2)),
                        new Object[] {2, 10, "a", "b"})
        );
    }

    @ParameterizedTest(name = "сортировка: {0}")
    @MethodSource("sortCases")
    void getSortedArray(String description, Map<String, Object>[] input, Object[] expected) {
        Map<String, Object>[] sorted = Tasks.getSortedArray(input, "value");
        assertArrayEquals(expected, values(sorted, "value"));
    }

    @Test
    @DisplayName("Сортировка устойчива: равные элементы сохраняют исходный порядок")
    void getSortedArrayIsStable() {
        Map<String, Object>[] input = arr(obj("first", 1), obj("x", 0), obj("second", 1), obj("third", 1));
        Map<String, Object>[] sorted = Tasks.getSortedArray(input, "value");
        assertArrayEquals(new Object[] {"x", "first", "second", "third"}, values(sorted, "name"));
    }

    @Test
    @DisplayName("Исходный массив не изменяется, возвращается новый массив")
    void getSortedArrayDoesNotModifyInput() {
        Map<String, Object>[] input = arr(obj("a", 3), obj("b", 1), obj("c", 2));
        Map<String, Object>[] sorted = Tasks.getSortedArray(input, "value");
        assertArrayEquals(new Object[] {3, 1, 2}, values(input, "value"));
        assertNotSame(input, sorted);
    }

    @Test
    @DisplayName("Сортировка по другому ключу (name)")
    void getSortedArrayByAnotherKey() {
        Map<String, Object>[] input = arr(obj("Сергей", 1), obj("Анна", 2), obj("Мария", 3));
        Map<String, Object>[] sorted = Tasks.getSortedArray(input, "name");
        assertArrayEquals(new Object[] {"Анна", "Мария", "Сергей"}, values(sorted, "name"));
        assertSame(input[1], sorted[0]); // в результате те же объекты, а не копии
    }

    // ===================== Задание 7. cesar =====================

    @ParameterizedTest(name = "cesar(''{0}'', {1}, {2}) = ''{3}''")
    @CsvSource({
            "'эзтыхз фзъзъз', 8, decode, 'хакуна матата'",   // сообщение из задания
            "'хакуна матата', 8, encode, 'эзтыхз фзъзъз'",
            "'абв', 1, encode, 'бвг'",
            "'бвг', 1, decode, 'абв'",
            "'я', 1, encode, 'а'",              // переход через конец алфавита
            "'а', 1, decode, 'я'",              // переход через начало алфавита
            "'е', 1, encode, 'ё'",              // буква ё входит в алфавит
            "'ё', 1, encode, 'ж'",
            "'Я', 1, encode, 'А'",              // заглавные буквы
            "'Привет, мир!', 3, encode, 'Тулезх, плу!'",
            "'Hello 123', 5, encode, 'Hello 123'", // символы вне алфавита не меняются
            "'абв', 0, encode, 'абв'",          // нулевой сдвиг
            "'абв', 33, encode, 'абв'",         // сдвиг на длину алфавита
            "'абв', 34, encode, 'бвг'",         // сдвиг больше длины алфавита
            "'абв', -1, encode, 'яаб'",         // отрицательный сдвиг
            "'', 5, encode, ''"                 // пустая строка
    })
    void cesar(String str, int shift, String action, String expected) {
        assertEquals(expected, Tasks.cesar(str, shift, action));
    }

    @ParameterizedTest(name = "decode(encode(s, {0}), {0}) == s")
    @ValueSource(ints = {1, 3, 8, 16, 32, 33, 100, -5, -40})
    void cesarRoundTrip(int shift) {
        String text = "Съешь же ещё этих мягких французских булок, да выпей чаю! ABC 123";
        assertEquals(text, Tasks.cesar(Tasks.cesar(text, shift, "encode"), shift, "decode"));
    }

    @ParameterizedTest(name = "action = ''{0}'' — исключение")
    @ValueSource(strings = {"", "crypt", "ENCODE", "Decode"})
    void cesarInvalidAction(String action) {
        assertThrows(IllegalArgumentException.class, () -> Tasks.cesar("абв", 1, action));
    }
}
