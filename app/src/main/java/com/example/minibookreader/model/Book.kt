package com.example.minibookreader.model

import com.google.gson.annotations.SerializedName

data class Book(
    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("author")
    val author: String,

    @SerializedName("description")
    val description: String?,

    @SerializedName("cover_image")
    val cover_image: String?
)