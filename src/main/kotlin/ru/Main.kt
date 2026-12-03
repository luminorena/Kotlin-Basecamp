import ru.basecamp.library.io.BookInput
import ru.basecamp.library.io.BookPrinter
import ru.basecamp.library.util.isValidIsbn

fun main() {
    val input = BookInput()
    val data = input.readBookData()

    val originalLanguage = data[0]
    val translator = data[1]
    val edition = data[2]
    val isbn = data[3]
    val title = data[4] ?: ""
    val author = data[5] ?: ""
    val year = data[6]?.toIntOrNull() ?: 0
    val pages = data[7]?.toIntOrNull() ?: 0
    val price = data[8]?.toDoubleOrNull() ?: 0.0
    val quantity = data[9]?.toIntOrNull() ?: 0

    val book = BookPrinter(
        title = title,
        author = author,
        year = year,
        pages = pages,
        price = price,
        initialCopies = quantity
    )

    val isbnStatus = if (isbn.isNullOrBlank()) {
        "не указан"
    } else if (isValidIsbn(isbn)) {
        "корректен"
    } else {
        "некорректен"
    }

    println()
    println("Введены данные:")
    println("ISBN: ${isbn ?: "—"} ($isbnStatus)")
    book.printBookCard(
        isbn = isbn,
        originalLanguage = originalLanguage,
        translator = translator,
        edition = edition,
        withFancyFrame = true
    )
}