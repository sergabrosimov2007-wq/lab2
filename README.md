# Лабораторная работа №2 (Java)

Язык: Java 17+, сборка: Maven, тесты: JUnit 5.

## Структура

```
src/main/java/lab2/
    Tasks.java         — задания 1–7 (pow, gcd, minDigit, fibb, pluralizeRecords, getSortedArray, cesar)
    Calculator.java    — задание 8.1, калькулятор
    PrimeChecker.java  — задание 8.2, проверка на простоту
    Main.java          — демонстрация работы всех функций (в т.ч. вывод массивов для задания 6)
src/test/java/lab2/
    CalculatorTest.java   — 8.1, модульные тесты калькулятора
    PrimeCheckerTest.java — 8.2, параметризованные тесты isPrime
    TasksTest.java        — 8.3, параметризованные тесты функций из заданий 1–7
```

## Запуск

```
mvn test                                         # запустить все тесты
mvn compile exec:java -Dexec.mainClass=lab2.Main # запустить демонстрацию
```

Или открыть папку в IntelliJ IDEA как Maven-проект и запустить `Main` / тесты кнопкой ▶.

## Задание 7 — ответ

Сообщение `эзтыхз фзъзъз` расшифровывается со сдвигом **8**: **«хакуна матата»**
(ответ также записан комментарием в `Tasks.java`).
