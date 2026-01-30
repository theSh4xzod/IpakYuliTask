package com.example.ipakyulimobilecardsscreen.data.remote.api.dto

import com.google.gson.annotations.SerializedName

data class CardDto(
    @SerializedName("id")
    val id: String,

    @SerializedName("pan")
    val pan: String,

    @SerializedName("balance")
    val balance: String,

    @SerializedName("expire")
    val expire: String,

    @SerializedName("currency")
    val currency: String,

    @SerializedName("is_virtual")
    val isVirtual: Boolean,

    @SerializedName("type")
    val type: String,

    @SerializedName("has_info")
    val hasInfo: Boolean,

    @SerializedName("pattern")
    val pattern: String,

    @SerializedName("vendor")
    val vendor: String,

    @SerializedName("is_active")
    val isActive: Boolean,

    @SerializedName("is_main")
    val isMain: Boolean,

    @SerializedName("is_hidden")
    val isHidden: Boolean,

    @SerializedName("is_owner")
    val isOwner: Boolean,

    @SerializedName("title")
    val title: String,

    @SerializedName("account")
    val account: String,

    @SerializedName("cover")
    val cover: CoverDto
)