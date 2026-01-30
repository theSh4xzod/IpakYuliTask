package com.example.ipakyulimobilecardsscreen.data.mapper

import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.UsefulDataDto
import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.UsefulDto
import com.example.ipakyulimobilecardsscreen.domain.model.Useful
import com.example.ipakyulimobilecardsscreen.domain.model.UsefulData

fun UsefulDataDto.toDomain() = UsefulData(
    id = id,
    image = image,
    important = important,
    lang = lang,
    link = link,
    showOrder = showOrder,
    state = state,
    title = title
)

fun UsefulDto.toDomain() = Useful(
    code = code,
    data = data.map { it.toDomain() },
    errorText = errorText,
    state = state
)