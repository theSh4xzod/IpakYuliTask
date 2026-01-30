package com.example.ipakyulimobilecardsscreen.data.mapper

import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.TransactionHistoryDto
import com.example.ipakyulimobilecardsscreen.domain.model.TransactionHistory

fun TransactionHistoryDto.toDomain() = TransactionHistory(
    id = id,
    date = date,
    time = time,
    amount = amount
)