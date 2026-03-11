package com.example.randomquoteapp.data.repository

import com.example.randomquoteapp.data.model.Quote

import com.example.randomquoteapp.data.services.RetrofitInstance

class QuoteRepository {

    suspend fun getRandomQuote(): Quote? {

        return try {

            val response = RetrofitInstance.api.getRandomQuote()

            if (response.isNotEmpty()) {
                response[0]
            } else {
                null
            }

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }

    }
}