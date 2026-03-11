package com.example.randomquoteapp.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.randomquoteapp.ui.screens.InfoScreen
import com.example.randomquoteapp.ui.screens.QuoteScreen
import com.example.randomquoteapp.viewModel.QuoteViewModel


@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val viewModel: QuoteViewModel = viewModel()

    NavHost(navController = navController, startDestination = "quote") {

        composable("quote") {
            QuoteScreen(viewModel, navController)
        }

        composable("info") {
            InfoScreen()
        }

    }
}