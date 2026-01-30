package com.example.ipakyulimobilecardsscreen.data.remote.api.dto

import com.google.gson.annotations.SerializedName

data class BankingServicesDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String
)
