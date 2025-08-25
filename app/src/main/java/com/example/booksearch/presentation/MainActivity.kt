package com.example.booksearch.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.booksearch.ui.theme.BookSearchTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookSearchTheme {
                BookSearch()
            }
        }
    }
}

@Composable
fun BookSearch(
    viewModel: BookViewModel = hiltViewModel()
) {

    val state  = viewModel.uiState.collectAsState()

    Scaffold {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(it)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = state.value.searchQuery,
                onValueChange = {viewModel.onSearchChange(it)},
                modifier = Modifier
                    .fillMaxWidth()
            )

            BookSearchResult(state.value)
        }
    }
}

@Composable
fun BookSearchResult(state: BookUiState) {
when {
    state.isLoading -> LinearProgressIndicator()
    state.books.isEmpty() && state.searchQuery.length >= 2 ->
        Text("No results for \"${state.searchQuery}\"")
    else -> {
        LazyColumn{
            items(state.books) { book ->
                Text(book.title)
            }
        }
    }
}

}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BookSearchTheme {
        Greeting("Android")
    }
}