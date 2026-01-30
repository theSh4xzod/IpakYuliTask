package com.example.ipakyulimobilecardsscreen.utils.state

import com.example.ipakyulimobilecardsscreen.domain.error.Failure

sealed class NetworkResult<out T> {
    object Loading: NetworkResult<Nothing>()
    data class Success<T>(val data: T): NetworkResult<T>()
    data class Error(val failure: Failure): NetworkResult<Nothing>()
}