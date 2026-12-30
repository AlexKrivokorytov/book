package com.example.krivo.book

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.krivo.book.data.BookStorage
import com.example.krivo.book.model.Book
import com.example.krivo.book.model.delete
import com.example.krivo.book.model.save
import com.example.krivo.book.navigation.AddBookRoute
import com.example.krivo.book.navigation.BookDetailsRoute
import com.example.krivo.book.navigation.BookListRoute
import com.example.krivo.book.navigation.EditBookRoute
import com.example.krivo.book.screens.AddBookScreen
import com.example.krivo.book.screens.BookDetailsScreen
import com.example.krivo.book.screens.BookListScreen

@Composable
fun BookTrackerApp() {
    val context = LocalContext.current
    val storage = remember { BookStorage(context) }
    var books by remember { mutableStateOf(storage.load()) }

    fun update(changed: List<Book>) {
        books = changed
        storage.save(changed)
    }

    val backStack = rememberNavBackStack(BookListRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<BookListRoute> {
                BookListScreen(
                    books = books,
                    onBookClick = { bookId ->
                        backStack.add(BookDetailsRoute(bookId))
                    },
                    onAddBook = {
                        backStack.add(AddBookRoute)
                    }
                )
            }

            entry<AddBookRoute> {
                AddBookScreen(
                    onCancel = {
                        backStack.removeLastOrNull()
                    },
                    onSave = { book ->
                        update(books.save(book))
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<EditBookRoute> { route ->
                AddBookScreen(
                    book = books.find { it.id == route.bookId },
                    onCancel = {
                        backStack.removeLastOrNull()
                    },
                    onSave = { book ->
                        update(books.save(book))
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<BookDetailsRoute> { route ->
                BookDetailsScreen(
                    book = books.find { it.id == route.bookId },
                    onBack = {
                        backStack.removeLastOrNull()
                    },
                    onToggleRead = {
                        books.find { it.id == route.bookId }?.let { book ->
                            update(books.save(book.copy(isRead = !book.isRead)))
                        }
                    },
                    onEdit = {
                        backStack.add(EditBookRoute(route.bookId))
                    },
                    onDelete = {
                        backStack.removeLastOrNull()
                        update(books.delete(route.bookId))
                    }
                )
            }
        }
    )
}
