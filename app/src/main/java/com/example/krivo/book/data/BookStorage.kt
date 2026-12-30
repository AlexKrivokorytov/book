package com.example.krivo.book.data

import android.content.Context
import androidx.core.content.edit
import com.example.krivo.book.model.Book
import com.example.krivo.book.model.decodeBooks
import com.example.krivo.book.model.encodeBooks

/** Keeps the catalogue between app launches. */
class BookStorage(context: Context) {
    private val preferences = context.getSharedPreferences("books", Context.MODE_PRIVATE)

    fun load(): List<Book> =
        preferences.getString(KEY, null)?.let(::decodeBooks) ?: sampleBooks

    fun save(books: List<Book>) {
        preferences.edit { putString(KEY, encodeBooks(books)) }
    }

    private companion object {
        const val KEY = "catalogue"

        val sampleBooks = listOf(
            Book(1, "Clean Code", "Robert C. Martin", "A handbook of agile software craftsmanship.", true),
            Book(2, "Kotlin in Action", "Dmitry Jemerov, Svetlana Isakova", null, false),
            Book(3, "Refactoring", "Martin Fowler", "Improving the design of existing code.", false)
        )
    }
}
