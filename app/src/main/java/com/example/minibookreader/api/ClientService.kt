package com.example.minibookreader.api

import com.example.minibookreader.model.Book
import com.example.minibookreader.model.BookResponse
import com.example.minibookreader.model.Chapter
import com.example.minibookreader.model.ChapterResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ClientService {
    @GET("books")
    suspend fun getAllBook(): Response<BookResponse>

    @GET("books/{id}")
    suspend fun getBook(@Path("id") id: Int): Response<Book>

    @GET("books/{id}/chapters")
    suspend fun getAllChapters(@Path("id") bookId: Int): Response<ChapterResponse>

    @GET("chapters/{id}")
    suspend fun getChapter(@Path("id") id: Int): Response<Chapter>
}