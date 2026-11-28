package lab2;

import java.math.BigInteger;
import java.util.Map;

/**
 * Лабораторная работа №2. Задания 1–7.
 */
public final class Tasks {

    private Tasks() {
    }

    // ===================== Задание 1. Возведение в степень =====================

    /**
     * Возвращает x в степени n (x умножается на себя n раз).
     * Поддерживаются только натуральные n (n >= 1).
     */
    public static double pow(double x, int n) {
        if (n < 1) {
            throw new IllegalArgumentException("n должно быть натуральным числом (n >= 1), получено: " + n);
        }
        double result = x;
        for (int i = 1; i < n; i++) {
            result *= x;
        }
        return result;
    }

    // ===================== Задание 2. НОД =====================

    /**
     * Возвращает наибольший общий делитель двух неотрицательных чисел (алгоритм Евклида).
     * НОД(0, 0) принимается равным 0.
     */
    public static long gcd(long a, long b) {
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Числа должны быть неотрицательными: a=" + a + ", b=" + b);
        }
        while (b != 0) {
            long r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // ===================== Задание 3. Наименьшая цифра =====================

    /**
     * Возвращает наименьшую цифру целого неотрицательного числа x.
     */
    public static int minDigit(long x) {
        if (x < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным: " + x);
        }
        int min = (int) (x % 10);
        x /= 10;
        while (x > 0) {
            int digit = (int) (x % 10);
            if (digit < min) {
                min = digit;
            }
            x /= 10;
        }
        return min;
    }

    // ===================== Задание 4. Числа Фибоначчи =====================

    public static final int FIBB_MAX_N = 1000;

    /**
     * Возвращает n-ое число Фибоначчи: F(0)=0, F(1)=1, F(n)=F(n-1)+F(n-2).
     * Для 0 <= n <= 1000. BigInteger нужен, т.к. F(1000) содержит 209 цифр
     * и не помещается ни в long, ни в double.
     */
    public static BigInteger fibb(int n) {
        if (n < 0 || n > FIBB_MAX_N) {
            throw new IllegalArgumentException("n должно быть в диапазоне 0..1000, получено: " + n);
        }
        BigInteger prev = BigInteger.ZERO; // F(0)
        BigInteger curr = BigInteger.ONE;  // F(1)
        if (n == 0) {
            return prev;
        }
        for (int i = 2; i <= n; i++) {
            BigInteger next = prev.add(curr);
            prev = curr;
            curr = next;
        }
        return curr;
    }

    // ===================== Задание 5. Множественное число =====================

    /**
     * Возвращает фразу "В результате выполнения запроса было найдено n записей"
     * с правильными формами слов для конкретного n:
     * 1, 21, 101 ...      -> "была найдена n запись"
     * 2-4, 22-24 ...      -> "были найдены n записи"
     * 0, 5-20, 25-30 ...  -> "было найдено n записей"
     */
    public static String pluralizeRecords(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("n должно быть неотрицательным: " + n);
        }
        long lastTwo = n % 100;
        long last = n % 10;

        String verb;
        String noun;
        if (last == 1 && lastTwo != 11) {
            verb = "была найдена";
            noun = "запись";
        } else if (last >= 2 && last <= 4 && (lastTwo < 12 || lastTwo > 14)) {
            verb = "были найдены";
            noun = "записи";
        } else {
            verb = "было найдено";
            noun = "записей";
        }
        return "В результате выполнения запроса " + verb + " " + n + " " + noun;
    }

    // ===================== Задание 6. Сортировка объектов =====================

    /**
     * Возвращает новый массив объектов, отсортированный по возрастанию значения свойства key.
     * Объект представлен как Map "ключ -> значение". Значение — число (Number) или строка (String).
     * Исходный массив не изменяется. Сортировка — вставками (устойчивая), без встроенных функций сортировки.
     * Если в массиве встречаются и числа, и строки, числа считаются меньше строк.
     */
    public static Map<String, Object>[] getSortedArray(Map<String, Object>[] array, String key) {
        @SuppressWarnings("unchecked")
        Map<String, Object>[] result = new Map[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        for (int i = 1; i < result.length; i++) {
            Map<String, Object> current = result[i];
            int j = i - 1;
            while (j >= 0 && compareValues(result[j].get(key), current.get(key)) > 0) {
                result[j + 1] = result[j];
                j--;
            }
            result[j + 1] = current;
        }
        return result;
    }

    /** Сравнение двух значений свойства: число с числом, строка со строкой. */
    static int compareValues(Object a, Object b) {
        boolean aNum = a instanceof Number;
        boolean bNum = b instanceof Number;
        if (aNum && bNum) {
            double x = ((Number) a).doubleValue();
            double y = ((Number) b).doubleValue();
            return x < y ? -1 : (x > y ? 1 : 0);
        }
        if (aNum) {
            return -1;
        }
        if (bNum) {
            return 1;
        }
        return compareStrings(String.valueOf(a), String.valueOf(b));
    }

    /** Лексикографическое сравнение строк по кодам символов (без String.compareTo). */
    static int compareStrings(String s1, String s2) {
        int len1 = s1.length();
        int len2 = s2.length();
        int min = len1 < len2 ? len1 : len2;
        for (int i = 0; i < min; i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            if (c1 != c2) {
                return c1 - c2;
            }
        }
        return len1 - len2;
    }

    // ===================== Задание 7. Шифр Цезаря =====================

    private static final String LOWER = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String UPPER = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
    private static final int ALPHABET_SIZE = 33;

    /*
     * Расшифровка сообщения "эзтыхз фзъзъз":
     * перебором всех 33 сдвигов найден сдвиг 8.
     * cesar("эзтыхз фзъзъз", 8, "decode") -> "хакуна матата"
     *
     * ОТВЕТ: "хакуна матата" (сдвиг = 8)
     */

    /**
     * Шифрование (action = "encode") и дешифровка (action = "decode") строки шифром Цезаря
     * по русскому алфавиту из 33 букв. Регистр сохраняется, символы вне алфавита не меняются.
     * Сдвиг может быть любым целым числом (в т.ч. отрицательным или больше 33).
     */
    public static String cesar(String str, int shift, String action) {
        int direction;
        if ("encode".equals(action)) {
            direction = 1;
        } else if ("decode".equals(action)) {
            direction = -1;
        } else {
            throw new IllegalArgumentException("action должен быть 'encode' или 'decode', получено: " + action);
        }
        int s = ((direction * shift) % ALPHABET_SIZE + ALPHABET_SIZE) % ALPHABET_SIZE;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int idx = indexOf(LOWER, c);
            if (idx >= 0) {
                sb.append(LOWER.charAt((idx + s) % ALPHABET_SIZE));
                continue;
            }
            idx = indexOf(UPPER, c);
            if (idx >= 0) {
                sb.append(UPPER.charAt((idx + s) % ALPHABET_SIZE));
                continue;
            }
            sb.append(c);
        }
        return sb.toString();
    }

    private static int indexOf(String alphabet, char c) {
        for (int i = 0; i < alphabet.length(); i++) {
            if (alphabet.charAt(i) == c) {
                return i;
            }
        }
        return -1;
    }
}
