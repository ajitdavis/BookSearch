package com.example.booksearch.data

data class Doc(
    val author_key: List<String>? = null,
    val author_name: List<String>? = null,
    val cover_i: Int? = null,
    val ebook_access: String,                // required
    val edition_count: Int,                  // required
    val key: String? = null,                    // "/works/OL82563W"
    val first_publish_year: Int? = null,
    val language: List<String>? = null,
    val subtitle: String? = null,
    val title: String                        // required
)