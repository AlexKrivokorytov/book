package com.example.krivo.book.data

import com.example.krivo.book.data.local.BookDao
import com.example.krivo.book.data.remote.BookApiService
import com.example.krivo.book.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

class BookRepository(
    private val dao: BookDao,
    private val apiService: BookApiService
) {
    fun observeBooks(): Flow<List<Book>> =
        dao.observeAll().map { entities ->
            entities.map { it.toBook() }
        }

    suspend fun addBook(book: Book) {
        dao.insert(book.toEntity())
    }

    suspend fun updateBook(book: Book) {
        dao.update(book.toEntity())
    }

    suspend fun refreshBooks(): RefreshResult {
        return try {
            val response = apiService.getBooks()
            val books = response.results.map { it.toBook() }
            dao.upsertAll(books.map { it.toEntity() })
            RefreshResult.Success
        } catch (e: IOException) {
            RefreshResult.Error("Network error: ${e.message}")
        } catch (e: HttpException) {
            RefreshResult.Error("Server error: ${e.code()}")
        } catch (e: SerializationException) {
            RefreshResult.Error("Data format error: ${e.message}")
        } catch (e: Exception) {
            // Check for coroutine cancellation
            if (e is kotlinx.coroutines.CancellationException) throw e
            RefreshResult.Error("Unknown error: ${e.message}")
        }
    }
}
