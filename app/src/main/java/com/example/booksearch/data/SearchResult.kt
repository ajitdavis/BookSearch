package com.example.booksearch.data

data class SearchResult(
    val docs: List<Doc>? = null,
    val documentation_url: String? = null,
    val numFound: Int? = null,
    val start: Int? = null
)