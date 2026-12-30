package com.example.krivo.book

import com.example.krivo.book.model.Book
import com.example.krivo.book.model.decodeBooks
import com.example.krivo.book.model.delete
import com.example.krivo.book.model.encodeBooks
import com.example.krivo.book.model.save
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LibraryTest {
    private val first = Book(1, "Dune", "Frank Herbert", null, false)

    @Test
    fun newBookGetsNextId() {
        val books = listOf(first).save(first.copy(id = 0, title = "Emma"))

        assertEquals(listOf(1, 2), books.map { it.id })
    }

    @Test
    fun savingExistingIdReplacesBook() {
        val books = listOf(first).save(first.copy(isRead = true))

        assertEquals(listOf(first.copy(isRead = true)), books)
    }

    @Test
    fun deleteRemovesOnlyThatBook() {
        val books = listOf(first, first.copy(id = 2)).delete(1)

        assertEquals(listOf(2), books.map { it.id })
    }

    @Test
    fun catalogueSurvivesEncoding() {
        assertEquals(listOf(first), decodeBooks(encodeBooks(listOf(first))))
        assertNull(decodeBooks("not json"))
    }
}
