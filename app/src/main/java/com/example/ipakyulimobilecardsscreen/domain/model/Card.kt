package com.example.ipakyulimobilecardsscreen.domain.model

data class Card (
    val id: String,

    val pan: String,

    val balance: String,

    val expire: String,

    val currency: String,

    val isVirtual: Boolean,

    val type: String,

    val hasInfo: Boolean,

    val pattern: String,

    val vendor: String,

    val isActive: Boolean,

    val isMain: Boolean,

    val isHidden: Boolean,

    val isOwner: Boolean,

    val title: String,

    val account: String,

    val cover: Cover,

    val isFlipped: Boolean = false
)