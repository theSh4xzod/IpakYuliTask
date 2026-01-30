package com.example.ipakyulimobilecardsscreen.utils.extension

import com.example.ipakyulimobilecardsscreen.R
import retrofit2.HttpException
import com.example.ipakyulimobilecardsscreen.utils.constants.Vendor
import com.example.ipakyulimobilecardsscreen.domain.error.Failure
import java.io.IOException
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

/**
 * A lazy-initialized decimal formatter for displaying balances.
 * It uses a space as a grouping separator for thousands and a dot for the decimal point.
 * Example: 1234567.89 -> "1 234 567.89"
 */
private val balanceFormatter by lazy {
    val symbols = DecimalFormatSymbols().apply {
        groupingSeparator = ' '
        decimalSeparator = '.'
    }
    DecimalFormat("#,##0.##", symbols)
}

/**
 * Converts a numeric string into a formatted balance string with grouping separators.
 *
 * This function takes a string, attempts to parse it as a [Double], and then formats it
 * using the [balanceFormatter]. If the string is not a valid number, it returns "0".
 *
 * @return A formatted string representing the balance (e.g., "1 234 567.89") or "0" on failure.
 */
fun String.toFormattedBalance(): String {
    val value = this.trim().toDoubleOrNull() ?: return "0"
    return balanceFormatter.format(value)
}

/**
 * Formats a raw card number string by inserting spaces every four digits.
 * This format is suitable for display on a large card item.
 *
 * Example: "8600123456789012" -> "8600 1234 5678 9012"
 *
 * @return The formatted card number string with spaces.
 */
fun String.formatCardNumberForBigItem(): String {
    val digitsOnly = this.replace("\\s".toRegex(), "")
    val formatted = StringBuilder()
    for (i in digitsOnly.indices) {
        if (i % 4 == 0 && i > 0) {
            formatted.append(" ")
        }
        formatted.append(digitsOnly[i])
    }
    return formatted.toString()
}


/**
 * Formats a raw card number string to show only the last part of it, with spaces.
 * This format is suitable for display on a small, compact list item.
 * It typically shows the last 8 digits, formatted.
 *
 * Example: "8600123456789012" -> "5678 9012"
 *
 * @return The formatted last part of the card number string.
 */
fun String.formatCardNumberForLittleItem(): String {
    val digitsOnly = this.replace("\\s".toRegex(), "")
    val formatted = StringBuilder()
    for (i in digitsOnly.indices) {
        if (i % 4 == 0 && i > 0) {
            formatted.append(" ")
        }
        formatted.append(digitsOnly[i])
    }
    val formattedCardNumber = formatted.toString().substring(formatted.length / 2 + 1)
    return formattedCardNumber
}


/**
 * Maps a vendor identifier string from the API to a display-friendly vendor name.
 *
 * This function uses the [Vendor] enum to match the input and returns a capitalized,
 * human-readable name (e.g., "visa" -> "Visa"). If no match is found, it returns an empty string.
 *
 * @return A displayable vendor name like "Visa", "Mastercard", etc., or an empty string if unknown.
 */
fun String.getFormattedVendorResId(): Int {
    val vendor = this
    return when(vendor) {
        Vendor.VISA.value -> R.string.vendor_visa
        Vendor.MASTERCARD.value -> R.string.vendor_mastercard
        Vendor.HUMO.value -> R.string.vendor_humo
        Vendor.UZCARD.value -> R.string.vendor_uzcard
        else -> 0
    }
}

/**
 * Converts an exception into a [Failure] enum value.
 *
 */
fun Exception.toFailure(): Failure = when (this) {
    is HttpException -> {
        when (this.code()) {
            400 -> Failure.BadRequest
            401 -> Failure.Unauthorized
            403 -> Failure.Forbidden
            404 -> Failure.NotFound
            500 -> Failure.InternalServerError
            else -> Failure.Unknown
        }
    }
    is IOException -> Failure.NoInternet
    else -> Failure.Unknown
}
