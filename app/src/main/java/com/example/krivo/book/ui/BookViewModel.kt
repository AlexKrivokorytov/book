package com.example.krivo.book.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.krivo.book.BookTrackerApplication
import com.example.krivo.book.data.BookRepository
import com.example.krivo.book.data.RefreshResult
import com.example.krivo.book.model.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookViewModel(
    private val repository: BookRepository
) : ViewModel() {
    private val _refreshState = MutableStateFlow(RefreshState())

    val uiState: StateFlow<BookListUiState> = combine(
        repository.observeBooks(),
        _refreshState
    ) { books, refresh ->
        BookListUiState(
            books = books,
            isLoading = refresh.isLoading,
            errorMessage = refresh.errorMessage
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BookListUiState()
    )

    fun refreshBooks() {
        viewModelScope.launch {
            _refreshState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val result = repository.refreshBooks()
                if (result is RefreshResult.Error) {
                    _refreshState.update { it.copy(errorMessage = result.message) }
                }
            } finally {
                _refreshState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun addBook(
        title: String,
        author: String,
        description: String?,
        isRead: Boolean
    ) {
        viewModelScope.launch {
            repository.addBook(
                Book(
                    id = 0,
                    title = title,
                    author = author,
                    description = description,
                    isRead = isRead
                )
            )
        }
    }

    fun toggleBookRead(bookId: Int) {
        viewModelScope.launch {
            val book = uiState.value.books
                .firstOrNull { it.id == bookId }
                ?: return@launch

            repository.updateBook(
                book.copy(isRead = !book.isRead)
            )
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as BookTrackerApplication)
                BookViewModel(
                    repository = application.container.bookRepository
                )
            }
        }
    }
}

private data class RefreshState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
