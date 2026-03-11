package com.example.randomquoteapp.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.navigation.NavController
import com.example.randomquoteapp.viewModel.QuoteViewModel

@Composable
fun QuoteScreen(viewModel: QuoteViewModel, navController: NavController) {

    val quote = viewModel.quote

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {

            if (viewModel.isLoading) {
                CircularProgressIndicator()
            }

            quote?.let {

                Text(
                    text = "\"${it.q}\"",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "- ${it.a}")
            }

            viewModel.errorMessage?.let {
                Text(text = it)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { viewModel.loadQuote() }) {
                Text("Get New Quote")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(onClick = { navController.navigate("info") }) {
                Text("Info")
            }

        }
    }
}