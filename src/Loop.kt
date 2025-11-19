fun main() {
    println("=== Базовый пример repeat ===")
    println("Начинаем ритуал защиты!")
    repeat(5) {
        println("Заклинание защиты активировано!")
    }
    println("Замок защищен!")

    println("\n=== Repeat с ручным счетчиком ===")
    println("Начинаем ритуал защиты!")
    var index = 0
    repeat(5) {
        println("Заклинание защиты активировано! (Шаг ${index + 1})")
        index++
    }
    println("Замок защищен!")

    println("\n=== Repeat со встроенным параметром ===")
    println("Начинаем ритуал защиты!")
    repeat(5) { step ->
        println("Заклинание защиты активировано! (Шаг ${step + 1})")
    }
    println("Замок защищен!")

    println("\n=== Repeat с пропуском итерации ===")
    println("Начинаем усиленный ритуал защиты!")
    repeat(5) { step ->
        if (step == 2) {
            println("Пропускаем шаг ${step + 1} из-за магического вмешательства!")
            return@repeat // Пропускаем эту итерацию
        }
        println("Заклинание защиты активировано! (Шаг ${step + 1})")
    }
    println("Замок защищен!")

    println("\n=== Задание 5: Таблица умножения ===")
    val number = 5
    repeat(10) { i ->
        println("$number × ${i + 1} = ${number * (i + 1)}")
    }

    println("\n=== Таблицы умножения для чисел 2, 3, 4 ===")
    repeat(3) { tableIndex ->
        val num = tableIndex + 2
        println("\nТаблица умножения для $num:")
        repeat(10) { i ->
            println("$num × ${i + 1} = ${num * (i + 1)}")
        }
    }

    println("\n=== Обратный отсчет ===")
    println("Запуск через:")
    repeat(5) { step ->
        val seconds = 5 - step
        println("$seconds...")
    }
    println("ПУСК!")

    println("\n=== Построение треугольника ===")
    val height = 5
    repeat(height) { row ->
        repeat(row + 1) {
            print("*")
        }
        println()
    }

    println("\n=== Повторение с пользовательским вводом ===")
    print("Сколько раз повторить приветствие? ")
    val count = readln().toInt()

    repeat(count) { index ->
        println("Приветствие ${index + 1}: Добро пожаловать!")
    }

    println("\n=== Симуляция загрузки ===")
    val totalSteps = 10
    print("Загрузка: [")
    repeat(totalSteps) { step ->
        repeat(step) {
            print("=")
        }
        if (step < totalSteps - 1) {
            print(">")
        }
        repeat(1000000) { }
    }
    println("] Завершено!")

    println("\n=== Вложенные repeat (таблица Пифагора) ===")
    print("   ")
    repeat(10) { i -> print("${i + 1}\t") }
    println()

    repeat(10) { row ->
        print("${row + 1}  ")
        repeat(10) { col ->
            print("${(row + 1) * (col + 1)}\t")
        }
        println()
    }
}