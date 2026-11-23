package com.example.bookshelf.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookSearchResponse(
    @SerialName("docs") val docs: List<BookDto> = emptyList()
)

@Serializable
data class BookDto(
    @SerialName("title") val title: String = "Unknown Title",
    @SerialName("author_name") val authorNames: List<String>? = null,
    @SerialName("first_publish_year") val year: Int? = null
)