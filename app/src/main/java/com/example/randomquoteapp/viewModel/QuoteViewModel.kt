package com.example.randomquoteapp.viewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.randomquoteapp.data.model.Quote
import com.example.randomquoteapp.data.repository.QuoteRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.*

class QuoteViewModel : ViewModel() {

    private val repository = QuoteRepository()

    var quote by mutableStateOf<Quote?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadQuote() {

        viewModelScope.launch {

            isLoading = true
            errorMessage = null

            val result = repository.getRandomQuote()

            if (result != null) {
                quote = result
            } else {
                errorMessage = "Failed to load quote"
            }

            isLoading = false
        }
    }
}