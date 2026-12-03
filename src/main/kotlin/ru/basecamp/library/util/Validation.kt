package ru.basecamp.library.util

import java.math.BigInteger

private val CLEAN_REGEX = Regex("[\\s-]")
private val DIGITS_REGEX = Regex("\\d{13}")

fun cleanIsbn(rawIsbn: String?): String =
    rawIsbn?.replace(CLEAN_REGEX, "") ?: ""

fun isValidIsbn(rawIsbn: String?): Boolean {
    val isbn = cleanIsbn(rawIsbn)
    if (!isbn.matches(DIGITS_REGEX)) return false

    val sum = isbn.mapIndexed { i, ch ->
        ch.digitToInt() * if (i % 2 == 0) 1 else 3
    }.sum()

    return sum % 10 == 0
}

tailrec fun digitsSum(n: BigInteger, acc: Int = 0): Int {
    val ten = BigInteger.TEN
    return if (n < ten) acc + n.toInt()
    else digitsSum(n / ten, acc + (n % ten).toInt())
}
