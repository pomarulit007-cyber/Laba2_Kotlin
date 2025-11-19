fun main() {
    println("=== Базовые диапазоны ===")
    val numbers = 1..100
    val symbols = 'a'..'z'

    println("Диапазон чисел: $numbers")
    println("Диапазон символов: $symbols")

    println("\n=== Проверка вхождения в диапазон ===")
    print("Введите ваш уровень: ")
    val level = readln().toInt()

    if (level in 1..50) {
        println("Уровень $level соответствует требованиям! Вы можете зайти в данж!")
    } else {
        println("Высокий уровень! Вход запрещён!")
    }

    println("\n=== Различные типы диапазонов ===")

    val inclusiveRange = 1..10
    println("Включительный (1..10): ${inclusiveRange.toList()}")

    val halfOpenRange = 1 until 10
    println("Полуоткрытый (1 until 10): ${halfOpenRange.toList()}")

    val descendingRange = 10 downTo 1
    println("Убывающий (10 downTo 1): ${descendingRange.toList()}")

    val stepRange = 1..10 step 2
    println("С шагом 2 (1..10 step 2): ${stepRange.toList()}")

    println("\n=== Символьные диапазоны ===")
    val letters = 'z' downTo 'a'
    println("Буквы от z до a: ${letters.toList()}")

    println("\n=== Практические примеры ===")

    val range1 = 5 until 11
    println("Диапазон 5 until 11: ${range1.toList()}")

    val range2 = 10..50 step 3
    println("Диапазон 10..50 step 3: ${range2.toList()}")

    println("\n=== Проверка НЕ вхождения ===")
    print("Введите число от 1 до 100: ")
    val num = readln().toInt()

    if (num !in 10..50) {
        println("Число $num НЕ входит в диапазон от 10 до 50")
    } else {
        println("Число $num входит в диапазон от 10 до 50")
    }

    println("\n=== Задание 3: Проверка диапазона ===")
    print("Введите число от 1 до 100: ")
    val number = readln().toInt()

    if (number in 10..50) {
        println("Число $number входит в диапазон от 10 до 50.")
    } else {
        println("Число $number не входит в диапазон от 10 до 50.")
    }
}