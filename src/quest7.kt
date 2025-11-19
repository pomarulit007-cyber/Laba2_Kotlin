fun main() {
    println("=== Задание 7: Мини-опрос ===")
    print("Введите ваше имя: ")
    val name = readln()
    print("Введите ваш возраст: ")
    val age = readln().toInt()
    print("Введите ваш любимый цвет: ")
    val color = readln()

    println("Привет, $name! Тебе $age ${giveMeAge(age)}, и ты любишь $color.")
}

fun giveMeAge(age: Int): String {
    return if (age % 10 == 1 && age % 100 != 11) "год"
    else if (age % 10 in 2..4 && age % 100 !in 12..14) "года"
    else "лет"
}