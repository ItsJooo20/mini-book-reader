package com.example.minibookreader.model

import com.google.gson.annotations.SerializedName

data class BookResponse (
    @SerializedName("products")
    val data: List<Book>
)