package com.example.krivo.book.data.remote

import com.example.krivo.book.data.remote.dto.BooksResponseDto
import retrofit2.http.GET

interface BookApiService {
    @GET("books/")
    suspend fun getBooks(): BooksResponseDto
}
