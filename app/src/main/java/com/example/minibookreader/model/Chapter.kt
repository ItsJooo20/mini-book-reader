package com.example.minibookreader.model

import com.google.gson.annotations.SerializedName

data class Chapter(
    @SerializedName("id")
    val id: Int,

    @SerializedName("book_id")
    val book_id: Int,

    @SerializedName("chapter_number")
    val chapter_number: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("content")
    val content: String
)