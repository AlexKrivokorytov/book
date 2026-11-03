package com.example.krivo.book.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthorDto(
    val name: String
)

@Serializable
data class BookDto(
    val id: Int,
    val title: String,
    val authors: List<AuthorDto> = emptyList(),
    val summaries: List<String> = emptyList()
)

@Serializable
data class BooksResponseDto(
    val results: List<BookDto>
)
