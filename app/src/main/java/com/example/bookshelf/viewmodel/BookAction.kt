package com.example.bookshelf.viewmodel

import com.example.bookshelf.model.Book

sealed class BookAction {
    data class AddBook(val book: Book) : BookAction()

    data class ToggleFavorite(val id: Long) : BookAction()

    data class DeleteBook(val id: Long) : BookAction()
}