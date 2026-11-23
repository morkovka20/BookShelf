package com.example.bookshelf.model
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val author: String,
    val year: Int,
    val rating: Float,
    val isFavorite: Boolean = false,
    val isFromNetwork: Boolean = false
)