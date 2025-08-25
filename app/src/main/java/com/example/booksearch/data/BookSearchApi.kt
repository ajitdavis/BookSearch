package com.example.booksearch.data

import retrofit2.http.GET
import retrofit2.http.Query

interface BookSearchApi {

    @GET("search.json")
    suspend fun searchBooks(@Query("q") query: String): SearchResult
}