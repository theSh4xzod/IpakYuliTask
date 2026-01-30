package com.example.ipakyulimobilecardsscreen.data.mapper

import com.example.ipakyulimobilecardsscreen.data.remote.api.dto.BankingServicesDto
import com.example.ipakyulimobilecardsscreen.domain.model.BankingServices

fun BankingServicesDto.toDomain() = BankingServices(
    id = id,
    title = title
)