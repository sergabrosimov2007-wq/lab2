package lab2;

import java.util.HashMap;
import java.util.Map;

/**
 * Демонстрация работы всех заданий.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Задание 1. pow ===");
        System.out.println("pow(2, 10) = " + Tasks.pow(2, 10));
        System.out.println("pow(3, 3) = " + Tasks.pow(3, 3));
        System.out.println("pow(-2, 3) = " + Tasks.pow(-2, 3));

        System.out.println("\n=== Задание 2. gcd ===");
        System.out.println("gcd(48, 18) = " + Tasks.gcd(48, 18));
        System.out.println("gcd(17, 5) = " + Tasks.gcd(17, 5));
        System.out.println("gcd(0, 7) = " + Tasks.gcd(0, 7));

        System.out.println("\n=== Задание 3. minDigit ===");
        System.out.println("minDigit(5839) = " + Tasks.minDigit(5839));
        System.out.println("minDigit(907) = " + Tasks.minDigit(907));
        System.out.println("minDigit(7) = " + Tasks.minDigit(7));

        System.out.println("\n=== Задание 4. fibb ===");
        System.out.println("fibb(10) = " + Tasks.fibb(10));
        System.out.println("fibb(100) = " + Tasks.fibb(100));
        System.out.println("fibb(1000) = " + Tasks.fibb(1000));

        System.out.println("\n=== Задание 5. pluralizeRecords ===");
        long[] samples = {0, 1, 2, 5, 11, 21, 22, 112, 1001};
        for (long n : samples) {
            System.out.println(Tasks.pluralizeRecords(n));
        }

        System.out.println("\n=== Задание 6. getSortedArray ===");
        @SuppressWarnings("unchecked")
        Map<String, Object>[] people = new Map[] {
                person("Мария", 25),
                person("Алексей", 19),
                person("Сергей", 31),
                person("Ольга", 22),
                person("Борис", 19)
        };
        System.out.println("Исходный массив:");
        print(people);
        System.out.println("Отсортированный по ключу \"age\":");
        print(Tasks.getSortedArray(people, "age"));
        System.out.println("Отсортированный по ключу \"name\":");
        print(Tasks.getSortedArray(people, "name"));

        System.out.println("\n=== Задание 7. cesar ===");
        String encoded = Tasks.cesar("Привет, мир!", 3, "encode");
        System.out.println("encode(\"Привет, мир!\", 3) = " + encoded);
        System.out.println("decode(\"" + encoded + "\", 3) = " + Tasks.cesar(encoded, 3, "decode"));
        // Ответ на задание: сообщение "эзтыхз фзъзъз" зашифровано со сдвигом 8 -> "хакуна матата"
        System.out.println("decode(\"эзтыхз фзъзъз\", 8) = " + Tasks.cesar("эзтыхз фзъзъз", 8, "decode"));
    }

    private static Map<String, Object> person(String name, int age) {
        Map<String, Object> p = new HashMap<>();
        p.put("name", name);
        p.put("age", age);
        return p;
    }

    private static void print(Map<String, Object>[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("  {name=" + array[i].get("name") + ", age=" + array[i].get("age") + "}");
        }
    }
}
