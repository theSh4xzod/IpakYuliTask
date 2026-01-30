package com.example.ipakyulimobilecardsscreen.data.remote.api.dto

import com.google.gson.annotations.SerializedName

data class TransactionHistoryDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("date")
    val date: String,

    @SerializedName("time")
    val time: String,

    @SerializedName("amount")
    val amount: String
)
