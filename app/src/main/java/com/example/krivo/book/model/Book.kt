package com.example.krivo.book.model

import kotlinx.serialization.Serializable

@Serializable
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val description: String?,
    val isRead: Boolean
)
