package com.example.ipakyulimobilecardsscreen.data.remote.api.dto

import com.google.gson.annotations.SerializedName

data class CoverDto(
    @SerializedName("cover")
    val cover: String,

    @SerializedName("cover_mini")
    val coverMini: String,

    @SerializedName("logo_image")
    val logoImage: String,

    @SerializedName("logo_image_mini")
    val logoImageMini: String
)