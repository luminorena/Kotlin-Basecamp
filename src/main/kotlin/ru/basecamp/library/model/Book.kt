package ru.basecamp.library.model

class Book(
    val title: String,
    val author: String,
    val year: Int,
    val pages: Int,
    val price: Double,
    initialCopies: Int,
    val isbn: String? = null,
    val edition: String? = null,
    val originalLanguage: String? = null,
    val translator: String? = null
) {
    var copiesInStock: Int = initialCopies
        private set
    var totalLoans: Int = 0
        private set

    init {
        require(title.isNotBlank()) { "Название не может быть пустым" }
        require(author.isNotBlank()) { "Автор не может быть пустым" }
        require(year in 1450..2100) { "Год $year вне допустимого диапазона" }
        require(pages > 0) { "Страниц должно быть положительно, а не $pages" }
        require(price >= 0) { "Цена не может быть отрицательной" }
        require(initialCopies >= 0) { "Количество экземпляров не может быть отрицательным" }
    }

    val isAvailable: Boolean
        get() = copiesInStock > 0

    val shortTitle: String
        get() = if (title.length > 30) title.take(27) + "..." else title

    fun lend(): Boolean {
        if (!isAvailable) return false
        copiesInStock--
        totalLoans++
        return true
    }

    fun returnCopy() {
        copiesInStock++
    }

    fun printCard(withFancyFrame: Boolean = false) {
        val lines = buildList {
            add("Карточка книги:")
            add("Название: $title")
            add("Автор: $author")
            add("Год: $year")
            add("Количество страниц: $pages")
            add("Цена: $price")
            add("Количество: $copiesInStock")
            isbn?.let { add("ISBN: $it") }
            originalLanguage?.let { add("Язык оригинала: $it") }
            translator?.let { add("Переводчик: $it") }
            edition?.let { add("Издание: $it") }
        }

        if (withFancyFrame) {
            val width = 46
            val inner = width - 4
            println("╔" + "═".repeat(width - 2) + "╗")
            lines.flatMap { it.chunked(inner) }
                .forEach { println("║ ${it.padEnd(inner)} ║") }
            println("╚" + "═".repeat(width - 2) + "╝")
        } else {
            println(lines.joinToString("\n"))
        }
    }
}

fun readOptional(prompt: String): String? {
    print("$prompt (Enter, чтобы пропустить): ")
    return readln().trim().ifBlank { null }
}

fun readBookData(): Book {
    print("Название: ")
    val title = readln().trim()
    print("Автор: ")
    val author = readln().trim()
    print("Год: ")
    val year = readln().trim().toInt()
    print("Страниц: ")
    val pages = readln().trim().toInt()
    print("Цена: ")
    val price = readln().trim().replace(',', '.').toDouble()
    print("Экземпляров: ")
    val copies = readln().trim().toInt()

    return Book(
        title = title,
        author = author,
        year = year,
        pages = pages,
        price = price,
        initialCopies = copies,
        isbn = readOptional("ISBN"),
        edition = readOptional("Издание"),
        originalLanguage = readOptional("Язык оригинала"),
        translator = readOptional("Переводчик")
    )
}

