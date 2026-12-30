package com.example.krivo.book.model

import kotlinx.serialization.json.Json

/** Adds a new book (the id gets the next free value) or replaces the book with the same id. */
fun List<Book>.save(book: Book): List<Book> =
    if (any { it.id == book.id }) {
        map { if (it.id == book.id) book else it }
    } else {
        this + book.copy(id = (maxOfOrNull { it.id } ?: 0) + 1)
    }

fun List<Book>.delete(bookId: Int): List<Book> = filterNot { it.id == bookId }

fun encodeBooks(books: List<Book>): String = Json.encodeToString(books)

/** Returns null when the saved text cannot be read. */
fun decodeBooks(text: String): List<Book>? =
    runCatching { Json.decodeFromString<List<Book>>(text) }.getOrNull()
