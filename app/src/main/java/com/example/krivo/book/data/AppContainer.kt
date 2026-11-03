package com.example.krivo.book.data

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.krivo.book.data.local.AppDatabase
import com.example.krivo.book.data.remote.BookApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class AppContainer(context: Context) {
    private val baseUrl = "https://gutendex.com/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

    private val bookApiService: BookApiService by lazy {
        retrofit.create(BookApiService::class.java)
    }

    private val database: AppDatabase =
        Room.databaseBuilder<AppDatabase>(
            context = context.applicationContext,
            name = "book_tracker.db"
        )
            .setDriver(AndroidSQLiteDriver())
            .build()

    val bookRepository: BookRepository =
        BookRepository(
            dao = database.bookDao(),
            apiService = bookApiService
        )
}
