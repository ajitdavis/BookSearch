package com.example.booksearch.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.booksearch.domain.BookRepository
import com.example.booksearch.domain.BookSummary
import com.example.booksearch.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class BookViewModel @Inject constructor(
    private val bookRepository: BookRepository
) : ViewModel() {

    val searchText = MutableStateFlow("")

    fun onSearchChange(query: String) {
        searchText.value = query
    }

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val searchResult: StateFlow<BookUiState> = searchText.map { it.trim() }
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { q->
            if(q.length < 3) {
                flowOf(BookUiState(searchQuery = q))
            } else
                flow {
                    emit(BookUiState(isLoading = true))
                    val res = bookRepository.searchBooks(q)
                    when(res) {
                        is Result.Success ->emit(BookUiState(books = res.data, isLoading = false))
                        is Result.Error -> emit(BookUiState(isLoading = false, error = res.exception.message))
                    }
                }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), BookUiState())


    val uiState: StateFlow<BookUiState> =
        combine(searchText, searchResult) { searchText, searchResult ->
            searchResult.copy(searchQuery = searchText)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), BookUiState())
}

data class BookUiState(
    val searchQuery: String = "",
    val books: List<BookSummary> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
