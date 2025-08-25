package com.example.booksearch.data

import com.example.booksearch.domain.BookRepository
import com.example.booksearch.domain.BookSummary
import com.example.booksearch.util.Result
import javax.inject.Inject

class BookRepoImpl @Inject constructor(val api: BookSearchApi) : BookRepository {

    override suspend fun searchBooks(query: String): Result<List<BookSummary>> = try {
        val result = api.searchBooks(query)
        val data = result.docs?.map { it.toDomain() }.orEmpty()
        Result.Success(data = data)
    } catch (e: Exception) {
        Result.Error(e)
    }
}

private fun Doc.toDomain(): BookSummary {
    val author = author_name?.firstOrNull().orEmpty()
    val year = first_publish_year?.toString().orEmpty()
    val coverUrl = cover_i?.let { "https://covers.openlibrary.org/b/id/$it-M.jpg" }
    val workKey = key?.substringAfterLast("/") ?: ""

    return BookSummary(
        author = author,
        publishedYear = year,
        title = title,
        coverUrl = coverUrl,
        workKey = workKey,
        isBorrowable = (ebook_access == "borrowable")
    )
}
