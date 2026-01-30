package com.example.ipakyulimobilecardsscreen.data.remote.api.dto

import com.google.gson.annotations.SerializedName

data class UsefulDto(
    @SerializedName("data")
    val data: List<UsefulDataDto>,

    @SerializedName("state")
    val state: String,

    @SerializedName("error_text")
    val errorText: String,

    @SerializedName("code")
    val code: Int,
)