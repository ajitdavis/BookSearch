package com.example.booksearch.domain

import com.example.booksearch.util.Result

interface BookRepository {
    suspend fun searchBooks(query: String): Result<List<BookSummary>>
}