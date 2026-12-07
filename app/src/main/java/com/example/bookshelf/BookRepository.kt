package com.example.bookshelf

import com.example.bookshelf.model.Book
import com.example.bookshelf.network.OpenLibraryApi
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BookRepository @Inject constructor(
    private val bookDao: BookDao,
    private val api: OpenLibraryApi
) {
    fun getAllBooks(): Flow<List<Book>> = bookDao.getAllBooks()

    suspend fun addBook(book: Book) = bookDao.insertBook(book)

    suspend fun updateBook(book: Book) = bookDao.updateBook(book)

    suspend fun deleteBook(bookId: Long) = bookDao.deleteBookById(bookId)

    suspend fun searchAndSaveBooks(query: String) {
        val response = api.searchBooks(query)
        val booksFromNetwork = response.docs.map { dto ->
            Book(
                title = dto.title,
                author = dto.authorNames?.joinToString(", ") ?: "Unknown Author",
                description = "No description",
                year = dto.year ?: 0,
                rating = 0f,
                isFavorite = false,
                isFromNetwork = true
            )
        }
        bookDao.clearNetworkCache()
        for (book in booksFromNetwork) {
            bookDao.insertBook(book)
        }
    }
}