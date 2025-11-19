fun main() {
    print("Введите первое число: ")
    val num1 = readln().toInt()
    print("Введите второе число: ")
    val num2 = readln().toInt()

    if (num1 > num2) {
        println("Число $num1 больше чем число $num2")
    } else {
        println("Число $num2 больше чем число $num1")
    }

    val max = if (num1 > num2) num1 else num2
    println("Максимальное число - $max")

    print("Введите ваш возраст: ")
    val age = readln().toInt()
    val status = if (age >= 18) "Взрослый" else "Ребёнок"
    println(status)

    print("Введите урон: ")
    val damage = readln().toInt()
    print("Щит активен? (введите да или нет): ")
    val shield = readln().lowercase() == "да"

    val finalDamage = if (shield) damage / 2 else damage
    println("Полученный урон: $finalDamage")

    println("\nЗадача: Доступ в закрытую зону")
    print("Введите ваш уровень: ")
    val lvl = readln().toInt()
    print("У вас есть VIP-статус? (true/false): ")
    val hasVIP = readln().toBoolean()

    if ((lvl >= 30 && hasVIP) || lvl >= 50) {
        println("Доступ разрешен!")
    } else {
        println("Доступ запрещен!")
    }

    println("\nЗадание 1: Проверка уровня доступа")
    print("Введите ваш уровень: ")
    val playerLevel = readln().toInt()

    val (statplayer, bonus) = when {
        playerLevel < 10 -> Pair("Новичок", 10)
        playerLevel < 50 -> Pair("Опытный", 30)
        else -> Pair("Легенда", 100)
    }

    println("$statplayer! Вы получаете +$bonus HP.")

    println("\nЗадание 2: Проверка возраста")
    print("Введите ваш возраст: ")
    val userAge = readln().toInt()

    val category = if (userAge < 12) "Вы ребёнок"
    else if (userAge <= 17) "Вы подросток"
    else "Вы взрослый"

    println(category)
}