package com.example.ipakyulimobilecardsscreen.domain.error

sealed class Failure {
    object BadRequest : Failure()
    object Unauthorized : Failure()
    object Forbidden : Failure()
    object NotFound : Failure()
    object InternalServerError : Failure()
    object Unknown : Failure()
    object NoInternet : Failure()
}