import ru.basecamp.library.io.readBookData
import ru.basecamp.library.model.Book
import ru.basecamp.library.util.isValidIsbn

fun main() {
    val book: Book = readBookData()

    println()
    println("Введены данные:")
    val isbn = book.isbn
    val isbnStatus = when {
        isbn.isNullOrBlank() -> "не указан"
        isValidIsbn(isbn) -> "корректен"
        else -> "некорректен"
    }
    println("ISBN: ${isbn ?: "—"} ($isbnStatus)")

    book.printCard()
    book.printCard(withFancyFrame = true)

    println()
    println("Выдача книги:")
    repeat(5) { attempt ->
        val ok = book.lend()
        println("Попытка ${attempt + 1}: ${if (ok) "выдана" else "нет в наличии"}")
    }

    book.returnCopy()
    println("Возврат одного экземпляра выполнен")

    println("Остаток: ${book.copiesInStock}")
    println("Всего выдач: ${book.totalLoans}")
}