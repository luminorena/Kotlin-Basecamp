package ru.basecamp.library.io

class BookPrinter(val title: String, val author: String, val year: Int, val pages: Int, val price: Double, val initialCopies: Int) {
        var copiesInStock: Int = initialCopies
        private set
                init {
                    require(title.isNotBlank()) { "Название не может быть пустым" }
                    require(author.isNotBlank()) { "Автор не может быть пустым" }
                    require(year in 1450..2100) { "Год $year вне допустимого диапазона" }
                    require(pages > 0) { "Страниц должно быть положительно, а не $pages" }
                    require(price >= 0) { "Цена не может быть отрицательной" }
                    require(initialCopies >= 0) { "Количество экземпляров не может быть отрицательным" }
                }

    fun printBookCard(
        isbn: String? = null,
        originalLanguage: String? = null,
        translator: String? = null,
        edition: String? = null,
        withFancyFrame: Boolean = false
    ) {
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
            lines
                .flatMap { it.chunked(inner) }
                .forEach { println("║ ${it.padEnd(inner)} ║") }
            println("╚" + "═".repeat(width - 2) + "╝")
        } else {
            println(lines.joinToString("\n"))
        }
    }
}