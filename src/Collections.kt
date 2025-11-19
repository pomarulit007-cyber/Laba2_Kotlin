fun main() {
    val films = listOf("Марвел", "Наруто", "Твое имя", "Побег из Шоушенка", "Форрест Гамп")

    println("Список фильмов:")
    for (film in films) {
        println(" - $film")
    }

    println("\nДлина названий фильмов:")
    for (film in films) {
        println("'$film' - ${film.length} символов")
    }

    println("Фильмы с рейтингом:")
    repeat(films.size) { index ->
        println("${index + 1}. ${films[index]} ★★★★★")
    }
}