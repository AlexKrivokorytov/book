package com.example.krivo.book.data

sealed interface RefreshResult {
    data object Success : RefreshResult
    data class Error(val message: String) : RefreshResult
}
