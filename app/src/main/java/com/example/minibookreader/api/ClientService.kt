package com.example.minibookreader.api

import com.example.minibookreader.model.BookResponse
import retrofit2.Response
import retrofit2.http.GET

interface ClientService {
    @GET("products")
    suspend fun getAllBook(): Response<BookResponse>
}