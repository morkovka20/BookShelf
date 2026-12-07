package com.example.bookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bookshelf.ui.screens.AddBookScreen
import com.example.bookshelf.ui.screens.BookDetailsScreen
import com.example.bookshelf.ui.screens.BookListScreen
import com.example.bookshelf.viewmodel.BookAction
import com.example.bookshelf.viewmodel.BookViewModel
import com.example.bookshelf.viewmodel.UiState

@Composable
fun AppNavigation(viewModel: BookViewModel = hiltViewModel()) {

    val navController = rememberNavController()
    val books by viewModel.books.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    NavHost(navController = navController, startDestination = "list") {

        composable("list") {
            BookListScreen(
                books = books,
                uiState = uiState,
                onBookClick = { id -> navController.navigate("details/$id") },
                onAddClick = { navController.navigate("add") },
                onAction = viewModel::onAction,
                onSearch = { query -> viewModel.searchBooks(query) }
            )
        }

        composable(
            route = "details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.LongType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getLong("itemId")
            val book = books.find { it.id == itemId }
            BookDetailsScreen(
                book = book,
                onBack = { navController.popBackStack() },
                onAction = viewModel::onAction
            )
        }

        composable("add") {
            AddBookScreen(
                onSave = { newBook ->
                    viewModel.onAction(BookAction.AddBook(newBook))
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}