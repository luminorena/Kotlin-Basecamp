package ru.basecamp.library.io

import ru.basecamp.library.model.Book

fun readOptionalString(prompt: String): String? {
    print("$prompt (Enter, чтобы пропустить): ")
    return readln().trim().ifBlank { null }
}

fun readOptionalInt(prompt: String): Int? {
    while (true) {
        print("$prompt (Enter, чтобы пропустить): ")
        val input = readln().trim()
        if (input.isEmpty()) return null
        input.toIntOrNull()?.let { return it }
        println("Введите целое число или нажмите Enter")
    }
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
        isbn = readOptionalString("ISBN"),
        edition = readOptionalInt("Издание"),
        originalLanguage = readOptionalString("Язык оригинала"),
        translator = readOptionalString("Переводчик")
    )
}