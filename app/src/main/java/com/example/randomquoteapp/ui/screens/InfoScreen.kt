package com.example.randomquoteapp.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.randomquoteapp.R

@Composable
fun InfoScreen() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text("Random Quote Generator")

            Spacer(modifier = Modifier.height(10.dp))

            Text(stringResource(R.string.this_app_generates_motivational_quotes_using_the_zenquotes_api))

            Spacer(modifier = Modifier.height(10.dp))

            Text("Developed with Kotlin, Android Jetpack Compose, follows mvvm structure. ")
        }

    }
}