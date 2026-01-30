package com.example.ipakyulimobilecardsscreen.data.remote.api.dto

import com.google.gson.annotations.SerializedName

data class UsefulDataDto(
    @SerializedName("id")
    val id: String,

    @SerializedName("title")
    val title: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("link")
    val link: String,

    @SerializedName("show_order")
    val showOrder: String,

    @SerializedName("state")
    val state: String,

    @SerializedName("lang")
    val lang: String,

    @SerializedName("important")
    val important: String
)