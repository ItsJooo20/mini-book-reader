package com.example.minibookreader.model

import com.google.gson.annotations.SerializedName

data class BookResponse(
    @SerializedName("success")
    val success: Boolean?,

    @SerializedName("data")
    val data: List<Book>
)

data class ChapterResponse(
    @SerializedName("success")
    val success: Boolean?,

    @SerializedName("data")
    val data: List<Chapter>
)