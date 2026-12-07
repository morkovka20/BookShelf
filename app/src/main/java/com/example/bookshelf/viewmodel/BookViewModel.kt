package com.example.bookshelf.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.BookRepository
import com.example.bookshelf.model.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class BookViewModel @Inject constructor(
    private val repository: BookRepository
) : ViewModel() {

    val books: StateFlow<List<Book>> = repository.getAllBooks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiState = MutableStateFlow<UiState>(UiState.Success)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun searchBooks(query: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                repository.searchAndSaveBooks(query)
                _uiState.value = UiState.Success
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Network Error")
            }
        }
    }

    fun onAction(action: BookAction) {
        viewModelScope.launch {
            when (action) {
                is BookAction.AddBook -> repository.addBook(action.book)
                is BookAction.ToggleFavorite -> {
                    val book = books.value.find { it.id == action.id }
                    if (book != null) {
                        repository.updateBook(book.copy(isFavorite = !book.isFavorite))
                    }
                }
                is BookAction.DeleteBook -> repository.deleteBook(action.id)
            }
        }
    }
}