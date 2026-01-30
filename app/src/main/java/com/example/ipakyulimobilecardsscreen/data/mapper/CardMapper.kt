package com.example.ipakyulimobilecardsscreen.data.mapper

import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.CardDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.CoverDto
import com.example.ipakyulimobilecardsscreen.domain.model.Card
import com.example.ipakyulimobilecardsscreen.domain.model.Cover

fun CoverDto.toDomain() = Cover(
    cover = cover,
    coverMini = coverMini,
    logoImage = logoImage,
    logoImageMini = logoImageMini
)

fun CardDto.toDomain() = Card(
    id = id,
    pan = pan,
    balance = balance,
    expire = expire,
    currency = currency,
    isVirtual = isVirtual,
    type = type,
    hasInfo = hasInfo,
    pattern = pattern,
    vendor = vendor,
    isActive = isActive,
    isMain = isMain,
    isHidden = isHidden,
    isOwner = isOwner,
    title = title,
    account = account,
    cover = cover.toDomain()
)
