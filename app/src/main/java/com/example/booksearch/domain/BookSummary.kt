package com.example.booksearch.domain

data class BookSummary(
    val title: String,
    val author: String,
    val publishedYear: String,
    val coverUrl: String?,
    val workKey: String,             // "OL82563W"
    val isBorrowable: Boolean
)
