package com.example.krivo.book.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.krivo.book.model.Book

@Composable
fun AddBookScreen(
    onSave: (Book) -> Unit,
    onCancel: () -> Unit,
    book: Book? = null
) {
    var title by rememberSaveable { mutableStateOf(book?.title.orEmpty()) }
    var author by rememberSaveable { mutableStateOf(book?.author.orEmpty()) }
    var description by rememberSaveable { mutableStateOf(book?.description.orEmpty()) }
    var isRead by rememberSaveable { mutableStateOf(book?.isRead ?: false) }

    AddBookForm(
        modifier = Modifier.fillMaxSize(),
        title = title,
        onTitleChange = { title = it },
        author = author,
        onAuthorChange = { author = it },
        description = description,
        onDescriptionChange = { description = it },
        isRead = isRead,
        onIsReadChange = { isRead = it },
        onClear = {
            title = ""
            author = ""
            description = ""
            isRead = false
        },
        onSave = {
            onSave(
                Book(
                    // Id 0 marks a book that is not in the catalogue yet.
                    id = book?.id ?: 0,
                    title = title.trim(),
                    author = author.trim(),
                    description = description.trim().takeIf { it.isNotEmpty() },
                    isRead = isRead
                )
            )
        },
        onCancel = onCancel
    )
}
