package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.BookRepository
import com.example.bookshelf.navigation.AppNavigation
import com.example.bookshelf.network.RetrofitClient
import com.example.bookshelf.ui.theme.BookshelfTheme
import com.example.bookshelf.viewmodel.BookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getInstance(applicationContext)
        val repository = BookRepository(database.bookDao(), RetrofitClient.api)

        setContent {
            BookshelfTheme {
                val viewModel: BookViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return BookViewModel(repository) as T
                        }
                    }
                )

                AppNavigation(viewModel = viewModel)
            }
        }
    }
}