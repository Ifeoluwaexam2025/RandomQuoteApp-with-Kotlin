package com.example.randomquoteapp.data.services

import com.example.randomquoteapp.data.model.Quote
import retrofit2.http.GET

interface QuoteApiService {

    @GET("random")
    suspend fun getRandomQuote(): List<Quote>

}